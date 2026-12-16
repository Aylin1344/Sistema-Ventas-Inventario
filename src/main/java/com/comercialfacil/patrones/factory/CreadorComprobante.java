/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.factory;

import com.comercialfacil.modelo.Venta;

public abstract class CreadorComprobante {

    public abstract Comprobante crear(Venta venta);

    protected void validarVenta(Venta venta) {

        if (venta == null || venta.getIdVenta() <= 0) {

            throw new IllegalArgumentException(
                    "La venta debe estar registrada.");
        }

        if (!"PAGADA".equals(venta.getNombreEstado())) {

            throw new IllegalStateException(
                    "La venta debe estar pagada.");
        }
    }
}