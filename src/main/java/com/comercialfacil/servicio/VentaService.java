/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.servicio;

import com.comercialfacil.dao.VentaDAO;
import com.comercialfacil.dao.DetalleVentaDAO;
import com.comercialfacil.modelo.Venta;
import com.comercialfacil.modelo.DetalleVenta;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class VentaService {

    private final VentaDAO ventaDAO = new VentaDAO();

    private final DetalleVentaDAO detalleDAO =
            new DetalleVentaDAO();

    public int registrarVenta(Connection cn, Venta venta)
            throws SQLException {

        if (venta.getDetalles().isEmpty()) {

            throw new IllegalArgumentException(
                    "La venta no contiene productos.");
        }

        venta.calcularTotal();

        int idVenta = ventaDAO.registrar(cn, venta);

        venta.setIdVenta(idVenta);

        for (DetalleVenta detalle : venta.getDetalles()) {

            detalleDAO.registrar(cn, idVenta, detalle);
        }

        return idVenta;
    }

    public void actualizarEstado(Connection cn,
            Venta venta, String estadoAnterior)
            throws SQLException {

        boolean actualizado = ventaDAO.actualizarEstado(
                cn,
                venta.getIdVenta(),
                estadoAnterior,
                venta.getNombreEstado()
        );

        if (!actualizado) {

            throw new SQLException(
                    "No se pudo actualizar el estado.");
        }
    }

    public Venta buscarVenta(Connection cn, int idVenta)
            throws SQLException {

        Venta venta = ventaDAO.buscarPorId(cn, idVenta);

        if (venta == null) {

            throw new IllegalArgumentException(
                    "La venta no existe.");
        }

        return venta;
    }

    public List<DetalleVenta> obtenerDetalles(
            Connection cn, int idVenta) throws SQLException {

        return detalleDAO.listarPorVenta(cn, idVenta);
    }

    public List<Venta> listarVentas() throws SQLException {

        return ventaDAO.listar();
    }
}
