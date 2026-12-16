/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.patrones.facade.VentaFacade;
import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import com.comercialfacil.patrones.singleton.ConfiguracionSistema;
import javax.swing.*;
import java.awt.*;

public class FrmMenuPrincipal extends JFrame {

    private final Usuario usuario;

    private final VentaFacade facade = new VentaFacade();

    private final ProxyAdministrativo proxy;

    private JPanel contenido;

    public FrmMenuPrincipal(Usuario usuario) {

        this.usuario = usuario;

        proxy = new ProxyAdministrativo(usuario, facade);

        setTitle("Comercial Facil - Sistema de Gestion");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        setLayout(new BorderLayout());

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 7));

        menu.setBackground(new Color(23, 51, 84));
        menu.setPreferredSize(new Dimension(220, 0));

        menu.setBorder(BorderFactory.createEmptyBorder(
                20, 12, 20, 12));

        JLabel marca = new JLabel(
                "COMERCIAL FACIL", SwingConstants.CENTER);

        marca.setForeground(Color.WHITE);
        marca.setFont(new Font("Segoe UI", Font.BOLD, 18));

        menu.add(marca);

        contenido = new JPanel(new BorderLayout());
        contenido.setBackground(new Color(241, 245, 249));

        agregarBoton(menu, "Inicio", () -> mostrarInicio());

        agregarBoton(menu, "Productos",
                () -> mostrar(new FrmProductos(usuario, proxy)));

        if (usuario.esAdministrador()) {

            agregarBoton(menu, "Inventario",
                    () -> mostrar(new FrmInventario(
                            proxy, facade.getInventarioService())));
        }

        agregarBoton(menu, "Ventas",
                () -> mostrar(new FrmVentas(usuario, facade, proxy)));

        agregarBoton(menu, "Comprobantes",
                () -> mostrar(new FrmComprobantes()));

        if (usuario.esAdministrador()) {

            agregarBoton(menu, "Usuarios",
                    () -> mostrar(new FrmUsuarios(proxy)));

            agregarBoton(menu, "Reportes",
                    () -> mostrar(new FrmReportes(facade)));

            agregarBoton(menu, "Alertas",
                    () -> mostrar(new FrmAlertas(
                            facade.getInventarioService())));

            agregarBoton(menu, "Configuracion",
                    () -> mostrar(new FrmConfiguracion(proxy)));
        }

        agregarBoton(menu, "Cerrar sesion", () -> {

            new FrmLogin().setVisible(true);
            dispose();
        });

        add(menu, BorderLayout.WEST);
        add(contenido, BorderLayout.CENTER);

        mostrarInicio();
    }

    private void agregarBoton(JPanel menu,
            String texto, Runnable accion) {

        JButton boton = new JButton(texto);

        boton.setBackground(new Color(35, 70, 110));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);

        boton.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        boton.addActionListener(e -> {

            try {
                accion.run();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        menu.add(boton);
    }

    private void mostrar(JPanel panel) {

        contenido.removeAll();
        contenido.add(panel, BorderLayout.CENTER);
        contenido.revalidate();
        contenido.repaint();
    }

    private void mostrarInicio() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBackground(new Color(241, 245, 249));
        panel.setBorder(BorderFactory.createEmptyBorder(
                30, 30, 30, 30));

        String comercio = "Comercial Facil";

        try {

            comercio = ConfiguracionSistema.getInstancia()
                    .getNombreComercio();

        } catch (Exception e) {

            System.err.println(e.getMessage());
        }

        JLabel titulo = new JLabel(
                "<html><h1>" + comercio + "</h1>"
                + "Bienvenido, " + usuario.getNombre()
                + "<br>Rol: " + usuario.getRol()
                + "</html>");

        JPanel tarjetas = new JPanel(
                new GridLayout(2, 2, 15, 15));

        tarjetas.setOpaque(false);

        String[] modulos = {
            "Gestion de productos",
            "Registro de ventas",
            "Control de inventario",
            "Comprobantes"
        };

        for (String modulo : modulos) {

            JLabel tarjeta = new JLabel(
                    modulo, SwingConstants.CENTER);

            tarjeta.setOpaque(true);
            tarjeta.setBackground(Color.WHITE);
            tarjeta.setForeground(new Color(23, 51, 84));

            tarjeta.setFont(
                    new Font("Segoe UI", Font.BOLD, 20));

            tarjetas.add(tarjeta);
        }

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(tarjetas, BorderLayout.CENTER);

        mostrar(panel);
    }
}