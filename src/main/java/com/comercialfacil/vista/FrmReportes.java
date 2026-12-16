/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.modelo.Venta;
import com.comercialfacil.patrones.facade.VentaFacade;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public class FrmReportes extends JPanel {

    private final VentaFacade facade;

    private JComboBox<String> cboPeriodo = new JComboBox<>(
            new String[]{"HOY", "SEMANA", "MES", "TODAS"});

    private JLabel lblTotal = new JLabel("Ingresos: S/ 0.00");

    private JLabel lblCantidad = new JLabel("Ventas pagadas: 0");

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Usuario", "Fecha", "Total", "Estado"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    public FrmReportes(VentaFacade facade) {

        this.facade = facade;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JPanel superior = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Reportes de ventas");

        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        JPanel filtro = new JPanel();

        JButton consultar = new JButton("Consultar");

        filtro.add(new JLabel("Periodo:"));
        filtro.add(cboPeriodo);
        filtro.add(consultar);

        consultar.addActionListener(e -> cargar());

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(filtro, BorderLayout.SOUTH);

        add(superior, BorderLayout.NORTH);

        JTable tabla = new JTable(modelo);

        tabla.setRowHeight(27);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel resumen = new JPanel(new GridLayout(1, 2));

        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblCantidad.setFont(new Font("Segoe UI", Font.BOLD, 22));

        resumen.add(lblCantidad);
        resumen.add(lblTotal);

        add(resumen, BorderLayout.SOUTH);

        cargar();
    }

    private void cargar() {

        try {

            modelo.setRowCount(0);

            BigDecimal total = BigDecimal.ZERO;

            int cantidad = 0;

            LocalDate hoy = LocalDate.now();

            String periodo = cboPeriodo.getSelectedItem().toString();

            LocalDate inicio = switch (periodo) {

                case "HOY" -> hoy;

                case "SEMANA" -> hoy.with(
                        TemporalAdjusters.previousOrSame(
                                DayOfWeek.MONDAY));

                case "MES" -> hoy.withDayOfMonth(1);

                default -> LocalDate.MIN;
            };

            for (Venta v : facade.listarVentas()) {

                LocalDate fecha = v.getFecha().toLocalDate();

                if (fecha.isBefore(inicio)
                        || fecha.isAfter(hoy)) {

                    continue;
                }

                modelo.addRow(new Object[]{
                    v.getIdVenta(),
                    v.getIdUsuario(),
                    v.getFecha(),
                    v.getTotal(),
                    v.getNombreEstado()
                });

                if ("PAGADA".equals(v.getNombreEstado())) {

                    total = total.add(v.getTotal());

                    cantidad++;
                }
            }

            lblTotal.setText("Ingresos: S/ " + total);
            lblCantidad.setText("Ventas pagadas: " + cantidad);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}