/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.modelo.MovimientoInventario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimientoInventarioDAO {

    public void registrar(Connection cn,
            MovimientoInventario movimiento)
            throws SQLException {

        String sql = """
            INSERT INTO MovimientoInventario
            (idProducto, idUsuario, tipo,
             cantidad, fecha, motivo)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, movimiento.getIdProducto());
            ps.setInt(2, movimiento.getIdUsuario());
            ps.setString(3, movimiento.getTipo());
            ps.setInt(4, movimiento.getCantidad());
            ps.setTimestamp(5,
                    Timestamp.valueOf(movimiento.getFecha()));
            ps.setString(6, movimiento.getMotivo());

            ps.executeUpdate();
        }
    }

    public List<MovimientoInventario> listar()
            throws SQLException {

        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = """
            SELECT * FROM MovimientoInventario
            ORDER BY fecha DESC
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                lista.add(new MovimientoInventario(
                        rs.getInt("idMovimiento"),
                        rs.getInt("idProducto"),
                        rs.getInt("idUsuario"),
                        rs.getString("tipo"),
                        rs.getInt("cantidad"),
                        rs.getTimestamp("fecha").toLocalDateTime(),
                        rs.getString("motivo")
                ));
            }
        }

        return lista;
    }
}
