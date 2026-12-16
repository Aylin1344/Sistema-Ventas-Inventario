/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.vista;

import com.comercialfacil.dao.ProductoDAO;
import com.comercialfacil.modelo.Producto;
import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.patrones.proxy.ProxyAdministrativo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;

public class FrmProductos extends JPanel {

    private final ProductoDAO dao = new ProductoDAO();

    private final ProxyAdministrativo proxy;

    private final Usuario usuario;

    private JTextField txtCodigo = new JTextField();
    private JTextField txtNombre = new JTextField();
    private JTextField txtPrecio = new JTextField();
    private JTextField txtMinimo = new JTextField();

    private int idSeleccionado = 0;

    private DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Codigo", "Nombre", "Precio",
                "Stock", "Minimo", "Activo"}, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    private JTable tabla = new JTable(modelo);

    public FrmProductos(Usuario usuario,
            ProxyAdministrativo proxy) {

        this.usuario = usuario;
        this.proxy = proxy;

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel("Gestion de productos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));

        add(titulo, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout(10, 10));

        JPanel campos = new JPanel(new GridLayout(2, 4, 8, 8));

        campos.add(new JLabel("Codigo"));
        campos.add(new JLabel("Nombre"));
        campos.add(new JLabel("Precio S/"));
        campos.add(new JLabel("Stock minimo"));

        campos.add(txtCodigo);
        campos.add(txtNombre);
        campos.add(txtPrecio);
        campos.add(txtMinimo);

        JPanel botones = new JPanel();

        JButton nuevo = new JButton("Nuevo");
        JButton guardar = new JButton("Registrar");
        JButton actualizar = new JButton("Actualizar");
        JButton desactivar = new JButton("Desactivar");
        JButton recargar = new JButton("Recargar");

        nuevo.addActionListener(e -> limpiar());
        guardar.addActionListener(e -> guardar(false));
        actualizar.addActionListener(e -> guardar(true));
        desactivar.addActionListener(e -> desactivar());
        recargar.addActionListener(e -> cargar());

        if (usuario.esAdministrador()) {

            botones.add(nuevo);
            botones.add(guardar);
            botones.add(actualizar);
            botones.add(desactivar);

            inferior.add(campos, BorderLayout.CENTER);
        }

        botones.add(recargar);

        inferior.add(botones, BorderLayout.SOUTH);

        add(inferior, BorderLayout.SOUTH);

        tabla.setRowHeight(27);

        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                seleccionar();
            }
        });

        cargar();
    }

    private void cargar() {

        try {

            modelo.setRowCount(0);

            for (Producto p : dao.listar()) {

                modelo.addRow(new Object[]{
                    p.getIdProducto(),
                    p.getCodigo(),
                    p.getNombre(),
                    p.getPrecio(),
                    p.getStock(),
                    p.getStockMinimo(),
                    p.isEstado()
                });
            }

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void seleccionar() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            return;
        }

        idSeleccionado = (int) modelo.getValueAt(fila, 0);

        txtCodigo.setText(modelo.getValueAt(fila, 1).toString());
        txtNombre.setText(modelo.getValueAt(fila, 2).toString());
        txtPrecio.setText(modelo.getValueAt(fila, 3).toString());
        txtMinimo.setText(modelo.getValueAt(fila, 5).toString());
    }

    private void guardar(boolean actualizar) {

        try {

            if (actualizar && idSeleccionado == 0) {

                mensaje("Seleccione un producto.");
                return;
            }

            Producto p = new Producto(
                    actualizar ? idSeleccionado : 0,
                    txtCodigo.getText().trim(),
                    txtNombre.getText().trim(),
                    new BigDecimal(txtPrecio.getText()),
                    0,
                    Integer.parseInt(txtMinimo.getText()),
                    true
            );

            boolean resultado;

            if (actualizar) {

                Producto actual = dao.buscarPorId(idSeleccionado);

                p.setEstado(actual.isEstado());

                resultado = proxy.actualizarProducto(p);

            } else {

                resultado = proxy.registrarProducto(p);
            }

            mensaje(resultado
                    ? "Operacion realizada correctamente."
                    : "No se realizaron cambios.");

            limpiar();
            cargar();

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void desactivar() {

        try {

            if (idSeleccionado == 0) {

                mensaje("Seleccione un producto.");
                return;
            }

            int opcion = JOptionPane.showConfirmDialog(this,
                    "Desea desactivar el producto?");

            if (opcion == JOptionPane.YES_OPTION) {

                proxy.desactivarProducto(idSeleccionado);

                limpiar();
                cargar();
            }

        } catch (Exception e) {
            mensaje(e.getMessage());
        }
    }

    private void limpiar() {

        idSeleccionado = 0;
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtMinimo.setText("");
        tabla.clearSelection();
    }

    private void mensaje(String texto) {

        JOptionPane.showMessageDialog(this, texto);
    }
}