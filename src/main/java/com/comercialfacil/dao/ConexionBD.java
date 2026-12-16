/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/ComercialFacilDB"
            + "?serverTimezone=America/Lima";

    private static final String USUARIO = "comercial_app";

    private static final String CONTRASENA =
            System.getenv("COMERCIAL_DB_PASSWORD");

    private ConexionBD() {
    }

    public static Connection conectar() throws SQLException {

        if (CONTRASENA == null || CONTRASENA.isBlank()) {
            throw new SQLException(
                    "Contraseña de MySQL no configurada");
        }

        return DriverManager.getConnection(
                URL, USUARIO, CONTRASENA);
    }
}
