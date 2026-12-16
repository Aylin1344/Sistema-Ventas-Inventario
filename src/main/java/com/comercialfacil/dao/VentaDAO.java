/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.modelo.Venta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public int registrar(Connection cn, Venta venta)
            throws SQLException {

        String sql = """
            INSERT INTO Venta
            (idUsuario, fecha, total, estado)
            VALUES (?, ?, ?, ?)
            """;

        try (PreparedStatement ps = cn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, venta.getIdUsuario());
            ps.setTimestamp(2,
                    Timestamp.valueOf(venta.getFecha()));
            ps.setBigDecimal(3, venta.getTotal());
            ps.setString(4, venta.getNombreEstado());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("No se pudo registrar la venta.");
    }

    public boolean actualizarEstado(Connection cn,
            int idVenta, String anterior, String nuevo)
            throws SQLException {

        String sql = """
            UPDATE Venta SET estado = ?
            WHERE idVenta = ? AND estado = ?
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nuevo);
            ps.setInt(2, idVenta);
            ps.setString(3, anterior);

            return ps.executeUpdate() > 0;
        }
    }

    public Venta buscarPorId(Connection cn, int idVenta)
            throws SQLException {

        String sql = """
            SELECT * FROM Venta
            WHERE idVenta = ?
            FOR UPDATE
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idVenta);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirVenta(rs);
                }
            }
        }

        return null;
    }

    public List<Venta> listar() throws SQLException {

        List<Venta> lista = new ArrayList<>();

        String sql = """
            SELECT * FROM Venta
            ORDER BY fecha DESC
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirVenta(rs));
            }
        }

        return lista;
    }

    private Venta convertirVenta(ResultSet rs)
            throws SQLException {

        Venta venta = new Venta();

        venta.setIdVenta(rs.getInt("idVenta"));
        venta.setIdUsuario(rs.getInt("idUsuario"));
        venta.setFecha(
                rs.getTimestamp("fecha").toLocalDateTime());
        venta.setTotal(rs.getBigDecimal("total"));
        venta.cargarEstado(rs.getString("estado"));

        return venta;
    }
}