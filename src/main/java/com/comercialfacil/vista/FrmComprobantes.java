/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.dao.ComprobanteDAO;
import com.comercialfacil.patrones.factory.Comprobante;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FrmComprobantes extends JPanel {

    private final ComprobanteDAO dao = new ComprobanteDAO();

    private List<Comprobante> comprobantes = new ArrayList<>();

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Venta", "Tipo",
                "Numero", "Fecha", "Total"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    private JTable tabla = new JTable(modelo);

    public FrmComprobantes() {

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel("Comprobantes emitidos");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        tabla.setRowHeight(27);

        JPanel botones = new JPanel();

        JButton ver = new JButton("Ver comprobante");
        JButton recargar = new JButton("Recargar");

        ver.addActionListener(e -> verComprobante());
        recargar.addActionListener(e -> cargar());

        botones.add(ver);
        botones.add(recargar);

        add(botones, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {

        try {

            comprobantes = dao.listar();

            modelo.setRowCount(0);

            for (Comprobante c : comprobantes) {

                modelo.addRow(new Object[]{
                    c.getIdComprobante(),
                    c.getIdVenta(),
                    c.getTipo(),
                    c.getNumero(),
                    c.getFecha(),
                    c.getTotal()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void verComprobante() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione un comprobante.");

            return;
        }

        JTextArea texto = new JTextArea(
                comprobantes.get(fila).generarContenido());

        texto.setEditable(false);

        JOptionPane.showMessageDialog(this,
                new JScrollPane(texto),
                "Comprobante simulado",
                JOptionPane.INFORMATION_MESSAGE);
    }
}