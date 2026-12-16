/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.servicio.UsuarioService;
import javax.swing.*;
import java.awt.*;

public class FrmLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    private final UsuarioService servicio =
            new UsuarioService();

    public FrmLogin() {

        setTitle("Comercial Facil - Inicio de sesion");
        setSize(750, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel principal = new JPanel(new GridLayout(1, 2));

        JPanel izquierdo = new JPanel(new GridBagLayout());
        izquierdo.setBackground(new Color(23, 51, 84));

        JLabel marca = new JLabel(
                "<html><center>COMERCIAL FACIL<br><br>"
                + "<font size='3'>Sistema de Gestion de<br>"
                + "Ventas e Inventario</font></center></html>");

        marca.setForeground(Color.WHITE);
        marca.setFont(new Font("Segoe UI", Font.BOLD, 25));

        izquierdo.add(marca);

        JPanel derecho = new JPanel();
        derecho.setLayout(new BoxLayout(
                derecho, BoxLayout.Y_AXIS));

        derecho.setBackground(Color.WHITE);
        derecho.setBorder(BorderFactory.createEmptyBorder(
                35, 35, 25, 35));

        JLabel titulo = new JLabel("Bienvenido");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel subtitulo = new JLabel(
                "Ingresa tus credenciales");

        txtUsuario = new JTextField();
        txtContrasena = new JPasswordField();

        txtUsuario.setMaximumSize(new Dimension(500, 38));
        txtContrasena.setMaximumSize(new Dimension(500, 38));

        JButton btnIngresar = new JButton("INICIAR SESION");

        btnIngresar.setBackground(new Color(37, 99, 165));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setMaximumSize(new Dimension(500, 42));

        btnIngresar.addActionListener(e -> iniciarSesion());

        derecho.add(titulo);
        derecho.add(Box.createVerticalStrut(10));
        derecho.add(subtitulo);
        derecho.add(Box.createVerticalStrut(25));
        derecho.add(new JLabel("Usuario"));
        derecho.add(Box.createVerticalStrut(5));
        derecho.add(txtUsuario);
        derecho.add(Box.createVerticalStrut(15));
        derecho.add(new JLabel("Contrasena"));
        derecho.add(Box.createVerticalStrut(5));
        derecho.add(txtContrasena);
        derecho.add(Box.createVerticalStrut(25));
        derecho.add(btnIngresar);

        principal.add(izquierdo);
        principal.add(derecho);

        add(principal);

        getRootPane().setDefaultButton(btnIngresar);
    }

    private void iniciarSesion() {

        try {

            Usuario usuario = servicio.iniciarSesion(
                    txtUsuario.getText(),
                    new String(txtContrasena.getPassword())
            );

            if (usuario == null) {

                JOptionPane.showMessageDialog(this,
                        "Usuario o contrasena incorrectos.");

                return;
            }

            new FrmMenuPrincipal(usuario).setVisible(true);

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}