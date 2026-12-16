/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.facade;

import com.comercialfacil.dao.*;
import com.comercialfacil.modelo.*;
import com.comercialfacil.servicio.*;
import com.comercialfacil.patrones.factory.*;
import java.sql.*;
import java.util.List;

public class VentaFacade {

    private final VentaService ventaService =
            new VentaService();

    private final InventarioService inventarioService;

    private final PagoService pagoService =
            new PagoService();

    private final ComprobanteDAO comprobanteDAO =
            new ComprobanteDAO();

    public VentaFacade() {

        this(new InventarioService());
    }

    public VentaFacade(InventarioService inventarioService) {

        this.inventarioService = inventarioService;
    }

    public Comprobante realizarVenta(Venta venta,
            Pago pago, String tipoComprobante)
            throws SQLException {

        return confirmarVenta(venta, pago, tipoComprobante);
    }

    public Comprobante confirmarVenta(Venta venta,
            Pago pago, String tipoComprobante)
            throws SQLException {

        if (venta == null || venta.getIdVenta() != 0
                || !venta.permiteModificar()) {

            throw new IllegalArgumentException(
                    "La venta no es valida.");
        }

        CreadorComprobante creador;

        if ("BOLETA".equals(tipoComprobante)) {

            creador = new CreadorBoleta();

        } else if ("FACTURA".equals(tipoComprobante)) {

            creador = new CreadorFactura();

        } else {

            throw new IllegalArgumentException(
                    "Tipo de comprobante no valido.");
        }

        Comprobante comprobante;

        try (Connection cn = ConexionBD.conectar()) {

            cn.setAutoCommit(false);

            try {

                // Registrar venta pendiente
                ventaService.registrarVenta(cn, venta);

                // Confirmar pago simulado
                pagoService.procesarPago(venta, pago);

                // Actualizar inventario
                for (DetalleVenta detalle
                        : venta.getDetalles()) {

                    inventarioService.descontarStock(
                            cn,
                            detalle.getProducto().getIdProducto(),
                            detalle.getCantidad(),
                            venta.getIdUsuario(),
                            "Venta Nro. " + venta.getIdVenta()
                    );
                }

                // Aplicar patron State
                venta.pagar();

                ventaService.actualizarEstado(
                        cn, venta, "PENDIENTE");

                // Aplicar Factory Method
                comprobante = creador.crear(venta);

                if (!comprobanteDAO.registrar(
                        cn, comprobante)) {

                    throw new SQLException(
                            "No se pudo generar el comprobante.");
                }

                cn.commit();

            } catch (SQLException | RuntimeException e) {

                cn.rollback();

                venta.setIdVenta(0);
                venta.cargarEstado("PENDIENTE");

                if (pago != null) {
                    pago.setConfirmado(false);
                }

                throw e;
            }
        }

        // Aplicar Observer despues del commit
        for (DetalleVenta detalle : venta.getDetalles()) {

            inventarioService.verificarStock(
                    detalle.getProducto().getIdProducto());
        }

        return comprobante;
    }

    public void anularVenta(int idVenta, Usuario usuario)
            throws SQLException {

        if (usuario == null || !usuario.esAdministrador()) {

            throw new SecurityException(
                    "Solo el administrador puede anular ventas.");
        }

        List<DetalleVenta> detalles;

        try (Connection cn = ConexionBD.conectar()) {

            cn.setAutoCommit(false);

            try {

                Venta venta =
                        ventaService.buscarVenta(cn, idVenta);

                String estadoAnterior =
                        venta.getNombreEstado();

                boolean restaurar =
                        venta.requiereRestaurarStock();

                detalles = ventaService.obtenerDetalles(
                        cn, idVenta);

                // Validar anulacion mediante State
                venta.anular();

                if (restaurar) {

                    for (DetalleVenta detalle : detalles) {

                        inventarioService.aumentarStock(
                                cn,
                                detalle.getProducto()
                                        .getIdProducto(),
                                detalle.getCantidad(),
                                usuario.getIdUsuario(),
                                "Anulacion de venta Nro. "
                                + idVenta
                        );
                    }
                }

                ventaService.actualizarEstado(
                        cn, venta, estadoAnterior);

                cn.commit();

            } catch (SQLException | RuntimeException e) {

                cn.rollback();
                throw e;
            }
        }

        for (DetalleVenta detalle : detalles) {

            inventarioService.verificarStock(
                    detalle.getProducto().getIdProducto());
        }
    }

    public List<Venta> listarVentas() throws SQLException {

        return ventaService.listarVentas();
    }

    public InventarioService getInventarioService() {

        return inventarioService;
    }
}