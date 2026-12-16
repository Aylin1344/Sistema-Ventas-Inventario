/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.principal;

import com.comercialfacil.modelo.Producto;
import com.comercialfacil.modelo.DetalleVenta;
import com.comercialfacil.modelo.Venta;

import java.math.BigDecimal;

public class PruebaState {

    public static void main(String[] args) {

        Producto producto = new Producto(
                1,
                "P001",
                "Arroz 1 kg",
                new BigDecimal("4.50"),
                50,
                10,
                true
        );

        Venta venta = new Venta(1);

        DetalleVenta detalle = new DetalleVenta(
                0,
                0,
                producto,
                3,
                producto.getPrecio()
        );

        venta.agregarDetalle(detalle);

        System.out.println("===========================");
        System.out.println(" PRUEBA DEL PATRON STATE");
        System.out.println("===========================");

        System.out.println("Producto: "
                + producto.getNombre());

        System.out.println("Cantidad: "
                + detalle.getCantidad());

        System.out.println("Total: S/ "
                + venta.getTotal());

        System.out.println("Estado inicial: "
                + venta.getNombreEstado());

        venta.pagar();

        System.out.println("Estado despues del pago: "
                + venta.getNombreEstado());

        // Intentar pagar nuevamente
        try {

            venta.pagar();

        } catch (IllegalStateException e) {

            System.out.println("Validacion: "
                    + e.getMessage());
        }

        System.out.println("Requiere restaurar stock: "
                + venta.requiereRestaurarStock());

        venta.anular();

        System.out.println("Estado despues de anular: "
                + venta.getNombreEstado());

        // Intentar anular nuevamente
        try {

            venta.anular();

        } catch (IllegalStateException e) {

            System.out.println("Validacion: "
                    + e.getMessage());
        }

        // Comprobar una venta pendiente
        Venta ventaPendiente = new Venta(1);

        System.out.println("Venta pendiente requiere "
                + "restaurar stock: "
                + ventaPendiente.requiereRestaurarStock());

        ventaPendiente.anular();

        System.out.println("Estado final: "
                + ventaPendiente.getNombreEstado());
    }
}