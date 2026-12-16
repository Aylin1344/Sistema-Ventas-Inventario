/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.dao.UsuarioDAO;
import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmUsuarios extends JPanel {

    private final ProxyAdministrativo proxy;

    private JTextField txtNombre = new JTextField();
    private JTextField txtUsuario = new JTextField();
    private JPasswordField txtClave = new JPasswordField();

    private JComboBox<String> cboRol = new JComboBox<>(
            new String[]{"VENDEDOR", "ADMINISTRADOR"});

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Usuario", "Rol", "Activo"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    public FrmUsuarios(ProxyAdministrativo proxy) {

        this.proxy = proxy;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de usuarios");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(27);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout());

        JPanel campos = new JPanel(new GridLayout(2, 4, 8, 8));

        campos.add(new JLabel("Nombre completo"));
        campos.add(new JLabel("Usuario"));
        campos.add(new JLabel("Contrasena"));
        campos.add(new JLabel("Rol"));

        campos.add(txtNombre);
        campos.add(txtUsuario);
        campos.add(txtClave);
        campos.add(cboRol);

        JButton registrar = new JButton("Registrar usuario");

        registrar.addActionListener(e -> registrar());

        inferior.add(campos, BorderLayout.CENTER);
        inferior.add(registrar, BorderLayout.SOUTH);

        add(inferior, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {

        try {

            modelo.setRowCount(0);

            for (Usuario u : new UsuarioDAO().listar()) {

                modelo.addRow(new Object[]{
                    u.getIdUsuario(),
                    u.getNombre(),
                    u.getUsuario(),
                    u.getRol(),
                    u.isEstado()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void registrar() {

        try {

            boolean registrado = proxy.registrarUsuario(
                    txtNombre.getText(),
                    txtUsuario.getText(),
                    new String(txtClave.getPassword()),
                    cboRol.getSelectedItem().toString()
            );

            if (registrado) {

                JOptionPane.showMessageDialog(this,
                        "Usuario registrado correctamente.");

                txtNombre.setText("");
                txtUsuario.setText("");
                txtClave.setText("");

                cargar();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
