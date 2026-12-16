/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.modelo;

import com.comercialfacil.patrones.state.EstadoVenta;
import com.comercialfacil.patrones.state.EstadoPendiente;
import com.comercialfacil.patrones.state.EstadoPagada;
import com.comercialfacil.patrones.state.EstadoAnulada;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {

    private int idVenta;
    private int idUsuario;
    private LocalDateTime fecha;
    private BigDecimal total;
    private EstadoVenta estado;
    private final List<DetalleVenta> detalles;

    public Venta() {

        this.fecha = LocalDateTime.now();
        this.total = BigDecimal.ZERO;
        this.estado = new EstadoPendiente();
        this.detalles = new ArrayList<>();
    }

    public Venta(int idUsuario) {

        this();
        this.idUsuario = idUsuario;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public EstadoVenta getEstado() {
        return estado;
    }

    public void setEstado(EstadoVenta estado) {
        this.estado = estado;
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    public List<DetalleVenta> getDetalles() {
        return List.copyOf(detalles);
    }

    // Recuperar el estado almacenado en MySQL
    public void cargarEstado(String nombreEstado) {

        switch (nombreEstado) {

            case "PENDIENTE":
                estado = new EstadoPendiente();
                break;

            case "PAGADA":
                estado = new EstadoPagada();
                break;

            case "ANULADA":
                estado = new EstadoAnulada();
                break;

            default:
                throw new IllegalArgumentException(
                        "Estado de venta no valido.");
        }
    }

    // Agregar productos a una venta pendiente
    public void agregarDetalle(DetalleVenta detalle) {

        if (!estado.permiteModificar()) {
            throw new IllegalStateException(
                    "No se puede modificar esta venta.");
        }

        if (detalle == null
                || detalle.getProducto() == null) {

            throw new IllegalArgumentException(
                    "Debe seleccionar un producto.");
        }

        if (detalle.getCantidad() <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor a cero.");
        }

        if (!detalle.getProducto().isEstado()) {
            throw new IllegalArgumentException(
                    "El producto se encuentra inactivo.");
        }

        if (detalle.getPrecioUnitario() == null
                || detalle.getPrecioUnitario().signum() <= 0) {

            throw new IllegalArgumentException(
                    "El precio debe ser mayor a cero.");
        }

        // Evitar productos duplicados
        for (DetalleVenta d : detalles) {

            if (d.getProducto().getIdProducto()
                    == detalle.getProducto().getIdProducto()) {

                int nuevaCantidad = d.getCantidad()
                        + detalle.getCantidad();

                if (nuevaCantidad
                        > detalle.getProducto().getStock()) {

                    throw new IllegalArgumentException(
                            "Stock insuficiente.");
                }

                d.setCantidad(nuevaCantidad);
                calcularTotal();
                return;
            }
        }

        if (detalle.getCantidad()
                > detalle.getProducto().getStock()) {

            throw new IllegalArgumentException(
                    "Stock insuficiente.");
        }

        detalles.add(detalle);
        calcularTotal();
    }

    // Eliminar un producto de la venta
    public void eliminarDetalle(int idProducto) {

        if (!estado.permiteModificar()) {
            throw new IllegalStateException(
                    "No se puede modificar esta venta.");
        }

        detalles.removeIf(d ->
                d.getProducto().getIdProducto()
                == idProducto);

        calcularTotal();
    }

    // Modificar la cantidad de un producto
    public void modificarCantidad(int idProducto,
            int cantidad) {

        if (!estado.permiteModificar()) {
            throw new IllegalStateException(
                    "No se puede modificar esta venta.");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "Cantidad no valida.");
        }

        for (DetalleVenta detalle : detalles) {

            if (detalle.getProducto().getIdProducto()
                    == idProducto) {

                if (cantidad
                        > detalle.getProducto().getStock()) {

                    throw new IllegalArgumentException(
                            "Stock insuficiente.");
                }

                detalle.setCantidad(cantidad);
                calcularTotal();
                return;
            }
        }

        throw new IllegalArgumentException(
                "Producto no encontrado en la venta.");
    }

    // Calcular el importe total
    public BigDecimal calcularTotal() {

        total = BigDecimal.ZERO;

        for (DetalleVenta detalle : detalles) {

            total = total.add(detalle.getSubtotal());
        }

        return total;
    }

    // Delegar la operacion al estado actual
    public void pagar() {

        estado.pagar(this);
    }

    public void anular() {

        estado.anular(this);
    }

    public boolean requiereRestaurarStock() {

        return estado.requiereRestaurarStock();
    }

    public boolean permiteModificar() {

        return estado.permiteModificar();
    }
}