/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.servicio;

import com.comercialfacil.modelo.Pago;
import com.comercialfacil.modelo.Venta;
import java.util.Set;

public class PagoService {

    private static final Set<String> METODOS =
            Set.of("EFECTIVO", "TARJETA", "YAPE", "PLIN");

    public void procesarPago(Venta venta, Pago pago) {

        if (venta == null || pago == null) {

            throw new IllegalArgumentException(
                    "Datos de pago incompletos.");
        }

        if (!"PENDIENTE".equals(venta.getNombreEstado())) {

            throw new IllegalStateException(
                    "La venta no se encuentra pendiente.");
        }

        if (pago.isConfirmado()) {

            throw new IllegalStateException(
                    "El pago ya fue confirmado.");
        }

        if (pago.getMetodoPago() == null
                || !METODOS.contains(pago.getMetodoPago())) {

            throw new IllegalArgumentException(
                    "Metodo de pago no valido.");
        }

        if (pago.getMonto() == null
                || pago.getMonto().signum() <= 0) {

            throw new IllegalArgumentException(
                    "Monto no valido.");
        }

        if (pago.getMonto().compareTo(
                venta.getTotal()) != 0) {

            throw new IllegalArgumentException(
                    "El monto no coincide con el total.");
        }

        pago.setConfirmado(true);
    }
}
