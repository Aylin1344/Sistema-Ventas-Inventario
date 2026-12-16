/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.servicio;

import com.comercialfacil.dao.*;
import com.comercialfacil.modelo.*;
import com.comercialfacil.patrones.observer.Inventario;
import com.comercialfacil.patrones.observer.AlertaStock;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;

public class InventarioService {

    private final ProductoDAO productoDAO =
            new ProductoDAO();

    private final MovimientoInventarioDAO movimientoDAO =
            new MovimientoInventarioDAO();

    private final Inventario inventario = new Inventario();

    private final AlertaStock alertaStock = new AlertaStock();

    public InventarioService() {

        inventario.agregarObservador(alertaStock);
    }

    public void descontarStock(Connection cn,
            int idProducto, int cantidad,
            int idUsuario, String motivo)
            throws SQLException {

        if (!productoDAO.descontarStock(
                cn, idProducto, cantidad)) {

            throw new IllegalStateException(
                    "Stock insuficiente o producto inactivo.");
        }

        registrarMovimiento(cn, idProducto, idUsuario,
                "SALIDA", cantidad, motivo);
    }

    public void aumentarStock(Connection cn,
            int idProducto, int cantidad,
            int idUsuario, String motivo)
            throws SQLException {

        if (!productoDAO.aumentarStock(
                cn, idProducto, cantidad)) {

            throw new SQLException(
                    "No se pudo aumentar el stock.");
        }

        registrarMovimiento(cn, idProducto, idUsuario,
                "ENTRADA", cantidad, motivo);
    }

    private void registrarMovimiento(Connection cn,
            int idProducto, int idUsuario,
            String tipo, int cantidad, String motivo)
            throws SQLException {

        MovimientoInventario movimiento =
                new MovimientoInventario(
                        0,
                        idProducto,
                        idUsuario,
                        tipo,
                        cantidad,
                        LocalDateTime.now(),
                        motivo
                );

        movimientoDAO.registrar(cn, movimiento);
    }

    public void registrarEntrada(int idProducto,
            int cantidad, int idUsuario, String motivo)
            throws SQLException {

        try (Connection cn = ConexionBD.conectar()) {

            cn.setAutoCommit(false);

            try {

                aumentarStock(cn, idProducto,
                        cantidad, idUsuario, motivo);

                cn.commit();

            } catch (SQLException | RuntimeException e) {

                cn.rollback();
                throw e;
            }
        }

        verificarStock(idProducto);
    }

    public void registrarSalida(int idProducto,
            int cantidad, int idUsuario, String motivo)
            throws SQLException {

        try (Connection cn = ConexionBD.conectar()) {

            cn.setAutoCommit(false);

            try {

                descontarStock(cn, idProducto,
                        cantidad, idUsuario, motivo);

                cn.commit();

            } catch (SQLException | RuntimeException e) {

                cn.rollback();
                throw e;
            }
        }

        verificarStock(idProducto);
    }

    public void verificarStock(int idProducto) {

        try {

            Producto producto =
                    productoDAO.buscarPorId(idProducto);

            inventario.verificarStock(producto);

        } catch (SQLException e) {

            System.err.println(
                    "No se pudo verificar la alerta: "
                    + e.getMessage());
        }
    }

    public List<Producto> listarStockBajo()
            throws SQLException {

        return productoDAO.listarStockBajo();
    }

    public List<MovimientoInventario> listarMovimientos()
            throws SQLException {

        return movimientoDAO.listar();
    }

    public AlertaStock getAlertaStock() {

        return alertaStock;
    }

    public Inventario getInventario() {

        return inventario;
    }
}