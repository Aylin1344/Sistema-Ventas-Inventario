/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.dao.ProductoDAO;
import com.comercialfacil.modelo.Producto;
import com.comercialfacil.modelo.MovimientoInventario;
import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import com.comercialfacil.servicio.InventarioService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmInventario extends JPanel {

    private final ProxyAdministrativo proxy;
    private final InventarioService servicio;

    private JComboBox<Producto> cboProducto = new JComboBox<>();

    private JComboBox<String> cboTipo =
            new JComboBox<>(new String[]{"ENTRADA", "SALIDA"});

    private JTextField txtCantidad = new JTextField();
    private JTextField txtMotivo = new JTextField();

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Producto", "Usuario",
                "Tipo", "Cantidad", "Fecha", "Motivo"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    public FrmInventario(ProxyAdministrativo proxy,
            InventarioService servicio) {

        this.proxy = proxy;
        this.servicio = servicio;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel("Control de inventario");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(27);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout());

        JPanel campos = new JPanel(new GridLayout(2, 4, 8, 8));

        campos.add(new JLabel("Producto"));
        campos.add(new JLabel("Tipo"));
        campos.add(new JLabel("Cantidad"));
        campos.add(new JLabel("Motivo"));

        campos.add(cboProducto);
        campos.add(cboTipo);
        campos.add(txtCantidad);
        campos.add(txtMotivo);

        JButton registrar = new JButton("Registrar movimiento");

        registrar.addActionListener(e -> registrar());

        inferior.add(campos, BorderLayout.CENTER);
        inferior.add(registrar, BorderLayout.SOUTH);

        add(inferior, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {

        try {

            cboProducto.removeAllItems();

            for (Producto p : new ProductoDAO().listarActivos()) {

                cboProducto.addItem(p);
            }

            modelo.setRowCount(0);

            for (MovimientoInventario m
                    : servicio.listarMovimientos()) {

                modelo.addRow(new Object[]{
                    m.getIdMovimiento(),
                    m.getIdProducto(),
                    m.getIdUsuario(),
                    m.getTipo(),
                    m.getCantidad(),
                    m.getFecha(),
                    m.getMotivo()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void registrar() {

        try {

            Producto p = (Producto) cboProducto.getSelectedItem();

            if (p == null) {

                throw new IllegalArgumentException(
                        "Seleccione un producto.");
            }

            int cantidad = Integer.parseInt(txtCantidad.getText());

            String motivo = txtMotivo.getText().trim();

            if (cantidad <= 0 || motivo.isBlank()) {

                throw new IllegalArgumentException(
                        "Ingrese cantidad y motivo validos.");
            }

            if ("ENTRADA".equals(cboTipo.getSelectedItem())) {

                proxy.registrarEntrada(
                        p.getIdProducto(), cantidad, motivo);

            } else {

                proxy.registrarSalida(
                        p.getIdProducto(), cantidad, motivo);
            }

            JOptionPane.showMessageDialog(this,
                    "Movimiento registrado correctamente.");

            txtCantidad.setText("");
            txtMotivo.setText("");

            cargar();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
