/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.modelo.Producto;
import com.comercialfacil.servicio.InventarioService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmAlertas extends JPanel {

    private final InventarioService servicio;

    private JTextArea txtAlertas = new JTextArea();

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"Codigo", "Producto", "Stock",
                "Stock minimo", "Situacion"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    public FrmAlertas(InventarioService servicio) {

        this.servicio = servicio;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel("Alertas de inventario");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(27);

        txtAlertas.setEditable(false);

        JSplitPane division = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(tabla),
                new JScrollPane(txtAlertas));

        division.setResizeWeight(0.65);

        add(division, BorderLayout.CENTER);

        JButton recargar = new JButton("Actualizar alertas");

        recargar.addActionListener(e -> cargar());

        add(recargar, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {

        try {

            modelo.setRowCount(0);

            for (Producto p : servicio.listarStockBajo()) {

                modelo.addRow(new Object[]{
                    p.getCodigo(),
                    p.getNombre(),
                    p.getStock(),
                    p.getStockMinimo(),
                    p.getStock() == 0
                            ? "AGOTADO" : "STOCK BAJO"
                });
            }

            txtAlertas.setText(
                    "NOTIFICACIONES DEL PATRON OBSERVER\n\n");

            for (String alerta
                    : servicio.getAlertaStock().getAlertas()) {

                txtAlertas.append(alerta + "\n");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
