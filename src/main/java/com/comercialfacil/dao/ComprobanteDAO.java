/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.patrones.factory.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComprobanteDAO {

    public boolean registrar(Connection cn,
            Comprobante comprobante) throws SQLException {

        String sql = """
            INSERT INTO Comprobante
            (idVenta, tipo, numero, fecha, total)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (PreparedStatement ps = cn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, comprobante.getIdVenta());
            ps.setString(2, comprobante.getTipo());
            ps.setString(3, comprobante.getNumero());
            ps.setTimestamp(4,
                    Timestamp.valueOf(comprobante.getFecha()));
            ps.setBigDecimal(5, comprobante.getTotal());

            if (ps.executeUpdate() == 0) {
                return false;
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    comprobante.setIdComprobante(rs.getInt(1));
                }
            }

            return true;
        }
    }

    public List<Comprobante> listar() throws SQLException {

        List<Comprobante> lista = new ArrayList<>();

        String sql = """
            SELECT * FROM Comprobante
            ORDER BY fecha DESC
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirComprobante(rs));
            }
        }

        return lista;
    }

    public Comprobante buscarPorVenta(int idVenta)
            throws SQLException {

        String sql = """
            SELECT * FROM Comprobante
            WHERE idVenta = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idVenta);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirComprobante(rs);
                }
            }
        }

        return null;
    }

    private Comprobante convertirComprobante(ResultSet rs)
            throws SQLException {

        Comprobante comprobante;

        if ("BOLETA".equals(rs.getString("tipo"))) {

            comprobante = new Boleta(
                    rs.getInt("idVenta"),
                    rs.getString("numero"),
                    rs.getBigDecimal("total")
            );

        } else if ("FACTURA".equals(rs.getString("tipo"))) {

            comprobante = new Factura(
                    rs.getInt("idVenta"),
                    rs.getString("numero"),
                    rs.getBigDecimal("total")
            );

        } else {
            throw new SQLException(
                    "Tipo de comprobante desconocido.");
        }

        comprobante.setIdComprobante(
                rs.getInt("idComprobante"));

        comprobante.setFecha(
                rs.getTimestamp("fecha").toLocalDateTime());

        return comprobante;
    }
}