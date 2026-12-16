/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.principal;

import com.comercialfacil.dao.ConexionBD;
import com.comercialfacil.vista.FrmLogin;
import java.sql.Connection;
import javax.swing.*;

public class ComercialFacil {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());

                try (Connection cn = ConexionBD.conectar()) {

                    System.out.println("Conexion exitosa con MySQL");
                }

                new FrmLogin().setVisible(true);

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo iniciar el sistema:\n"
                        + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}