/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import com.comercialfacil.patrones.singleton.ConfiguracionSistema;
import javax.swing.*;
import java.awt.*;

public class FrmConfiguracion extends JPanel {

    private final ProxyAdministrativo proxy;

    private JTextField txtNombre = new JTextField();
    private JTextField txtDireccion = new JTextField();
    private JTextField txtMoneda = new JTextField();

    public FrmConfiguracion(ProxyAdministrativo proxy) {

        this.proxy = proxy;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                25, 25, 25, 25));

        JLabel titulo = new JLabel("Configuracion general");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(
                new GridLayout(0, 1, 8, 8));

        formulario.add(new JLabel("Nombre del comercio"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Direccion"));
        formulario.add(txtDireccion);

        formulario.add(new JLabel("Moneda"));
        formulario.add(txtMoneda);

        JButton guardar = new JButton("Guardar configuracion");

        guardar.addActionListener(e -> guardar());

        formulario.add(guardar);

        JPanel centro = new JPanel(new BorderLayout());

        centro.add(formulario, BorderLayout.NORTH);

        add(centro, BorderLayout.CENTER);

        cargar();
    }

    private void cargar() {

        try {

            ConfiguracionSistema config =
                    ConfiguracionSistema.getInstancia();

            txtNombre.setText(config.getNombreComercio());
            txtDireccion.setText(config.getDireccion());
            txtMoneda.setText(config.getMoneda());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void guardar() {

        try {

            proxy.actualizarConfiguracion(
                    txtNombre.getText(),
                    txtDireccion.getText(),
                    txtMoneda.getText()
            );

            JOptionPane.showMessageDialog(this,
                    "Configuracion actualizada correctamente.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
