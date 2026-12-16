/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.principal;

import com.comercialfacil.dao.UsuarioDAO;
import com.comercialfacil.servicio.UsuarioService;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class CrearUsuarios {

    public static void main(String[] args) {

        UsuarioService servicio = new UsuarioService();
        UsuarioDAO dao = new UsuarioDAO();

        try {

            if (dao.buscarPorUsuario("admin") == null) {

                String clave = solicitarClave("admin");

                servicio.registrar(
                        "Administrador General",
                        "admin",
                        clave,
                        "ADMINISTRADOR"
                );

                System.out.println(
                        "Administrador registrado correctamente.");
            } else {

                System.out.println(
                        "El administrador ya existe.");
            }

            if (dao.buscarPorUsuario("vendedor") == null) {

                String clave = solicitarClave("vendedor");

                servicio.registrar(
                        "Vendedor Comercial",
                        "vendedor",
                        clave,
                        "VENDEDOR"
                );

                System.out.println(
                        "Vendedor registrado correctamente.");
            } else {

                System.out.println(
                        "El vendedor ya existe.");
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String solicitarClave(String usuario) {

        JPasswordField campo = new JPasswordField();

        int opcion = JOptionPane.showConfirmDialog(
                null,
                campo,
                "Crear contrasena para " + usuario,
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion != JOptionPane.OK_OPTION) {

            throw new IllegalStateException(
                    "Registro cancelado.");
        }

        return new String(campo.getPassword());
    }
}