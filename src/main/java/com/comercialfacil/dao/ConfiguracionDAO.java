/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import java.sql.*;

public class ConfiguracionDAO {

    public String[] obtenerConfiguracion() throws SQLException {

        String sql = """
            SELECT nombreComercio, direccion, moneda
            FROM Configuracion
            WHERE idConfiguracion = 1
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new String[]{
                    rs.getString("nombreComercio"),
                    rs.getString("direccion"),
                    rs.getString("moneda")
                };
            }
        }

        throw new SQLException("No existe configuracion.");
    }

    public boolean actualizar(String nombre,
            String direccion, String moneda)
            throws SQLException {

        String sql = """
            UPDATE Configuracion
            SET nombreComercio = ?, direccion = ?, moneda = ?
            WHERE idConfiguracion = 1
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, direccion);
            ps.setString(3, moneda);

            return ps.executeUpdate() > 0;
        }
    }
}
