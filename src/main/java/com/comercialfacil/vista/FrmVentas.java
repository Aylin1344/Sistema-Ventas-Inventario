/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.dao.ProductoDAO;
import com.comercialfacil.modelo.*;
import com.comercialfacil.patrones.facade.VentaFacade;
import com.comercialfacil.patrones.factory.Comprobante;
import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmVentas extends JPanel {

    private final Usuario usuario;
    private final VentaFacade facade;
    private final ProxyAdministrativo proxy;

    private Venta venta;

    private JComboBox<Producto> cboProducto = new JComboBox<>();

    private JSpinner spCantidad =
            new JSpinner(new SpinnerNumberModel(1, 1, 99999, 1));

    private JComboBox<String> cboPago = new JComboBox<>(
            new String[]{"EFECTIVO", "TARJETA", "YAPE", "PLIN"});

    private JComboBox<String> cboComprobante = new JComboBox<>(
            new String[]{"BOLETA", "FACTURA"});

    private JLabel lblTotal = new JLabel("Total: S/ 0.00");

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Producto", "Cantidad",
                "Precio", "Subtotal"}, 0) {

        @Override
        public boolean isCellEditable(int f, int c) {
            return false;
        }
    };

    private JTable tabla = new JTable(modelo);

    public FrmVentas(Usuario usuario, VentaFacade facade,
            ProxyAdministrativo proxy) {

        this.usuario = usuario;
        this.facade = facade;
        this.proxy = proxy;

        venta = new Venta(usuario.getIdUsuario());

        setLayout(new BorderLayout(12, 12));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JPanel superior = new JPanel(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Registro de ventas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        JPanel seleccion = new JPanel(new GridLayout(2, 3, 8, 8));

        JButton agregar = new JButton("Agregar producto");

        seleccion.add(new JLabel("Producto"));
        seleccion.add(new JLabel("Cantidad"));
        seleccion.add(new JLabel("Accion"));

        seleccion.add(cboProducto);
        seleccion.add(spCantidad);
        seleccion.add(agregar);

        agregar.addActionListener(e -> agregarProducto());

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(seleccion, BorderLayout.CENTER);

        add(superior, BorderLayout.NORTH);

        tabla.setRowHeight(27);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new GridLayout(3, 1, 8, 8));

        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);

        JPanel pago = new JPanel(new GridLayout(2, 2, 8, 8));

        pago.add(new JLabel("Metodo de pago"));
        pago.add(new JLabel("Tipo de comprobante"));

        pago.add(cboPago);
        pago.add(cboComprobante);

        JPanel botones = new JPanel();

        JButton quitar = new JButton("Quitar producto");
        JButton confirmar = new JButton("Confirmar venta");
        JButton historial = new JButton("Historial de ventas");

        quitar.addActionListener(e -> quitarProducto());
        confirmar.addActionListener(e -> confirmarVenta());
        historial.addActionListener(e -> mostrarHistorial());

        botones.add(quitar);
        botones.add(confirmar);
        botones.add(historial);

        inferior.add(lblTotal);
        inferior.add(pago);
        inferior.add(botones);

        add(inferior, BorderLayout.SOUTH);

        cargarProductos();
    }

    private void cargarProductos() {

        try {

            cboProducto.removeAllItems();

            for (Producto p : new ProductoDAO().listarActivos()) {

                if (p.getStock() > 0) {
                    cboProducto.addItem(p);
                }
            }

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void agregarProducto() {

        try {

            Producto p = (Producto) cboProducto.getSelectedItem();

            if (p == null) {

                mensaje("Seleccione un producto.");
                return;
            }

            int cantidad = (int) spCantidad.getValue();

            venta.agregarDetalle(new DetalleVenta(
                    0, 0, p, cantidad, p.getPrecio()));

            actualizarTabla();

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void quitarProducto() {

        int fila = tabla.getSelectedRow();

        if (fila >= 0) {

            int id = (int) modelo.getValueAt(fila, 0);

            venta.eliminarDetalle(id);

            actualizarTabla();
        }
    }

    private void actualizarTabla() {

        modelo.setRowCount(0);

        for (DetalleVenta d : venta.getDetalles()) {

            modelo.addRow(new Object[]{
                d.getProducto().getIdProducto(),
                d.getProducto().getNombre(),
                d.getCantidad(),
                d.getPrecioUnitario(),
                d.getSubtotal()
            });
        }

        lblTotal.setText("Total: S/ " + venta.getTotal());
    }

    private void confirmarVenta() {

        try {

            Pago pago = new Pago(
                    cboPago.getSelectedItem().toString(),
                    venta.getTotal()
            );

            Comprobante comprobante = facade.realizarVenta(
                    venta,
                    pago,
                    cboComprobante.getSelectedItem().toString()
            );

            JTextArea texto = new JTextArea(
                    comprobante.generarContenido());

            texto.setEditable(false);

            JOptionPane.showMessageDialog(this,
                    new JScrollPane(texto),
                    "Venta registrada",
                    JOptionPane.INFORMATION_MESSAGE);

            venta = new Venta(usuario.getIdUsuario());

            actualizarTabla();
            cargarProductos();

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void mostrarHistorial() {

        try {

            DefaultTableModel datos = new DefaultTableModel(
                    new String[]{"ID", "Fecha", "Total", "Estado"}, 0) {

                @Override
                public boolean isCellEditable(int f, int c) {
                    return false;
                }
            };

            for (Venta v : facade.listarVentas()) {

                datos.addRow(new Object[]{
                    v.getIdVenta(),
                    v.getFecha(),
                    v.getTotal(),
                    v.getNombreEstado()
                });
            }

            JTable historial = new JTable(datos);

            JScrollPane scroll = new JScrollPane(historial);

            scroll.setPreferredSize(new Dimension(650, 300));

            if (usuario.esAdministrador()) {

                Object[] opciones = {"Anular seleccionada", "Cerrar"};

                int opcion = JOptionPane.showOptionDialog(
                        this, scroll, "Historial de ventas",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.PLAIN_MESSAGE,
                        null, opciones, opciones[1]);

                if (opcion == 0 && historial.getSelectedRow() >= 0) {

                    int id = (int) datos.getValueAt(
                            historial.getSelectedRow(), 0);

                    int confirmar = JOptionPane.showConfirmDialog(
                            this, "Desea anular la venta " + id + "?");

                    if (confirmar == JOptionPane.YES_OPTION) {

                        proxy.anularVenta(id);

                        mensaje("Venta anulada correctamente.");

                        cargarProductos();
                    }
                }

            } else {

                JOptionPane.showMessageDialog(this, scroll);
            }

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void mensaje(String texto) {

        JOptionPane.showMessageDialog(this, texto);
    }
}