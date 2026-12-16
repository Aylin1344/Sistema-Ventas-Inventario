/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.factory;

import com.comercialfacil.modelo.Venta;

public class CreadorBoleta extends CreadorComprobante {

    @Override
    public Comprobante crear(Venta venta) {

        validarVenta(venta);

        String numero = String.format(
                "B001-%08d", venta.getIdVenta());

        return new Boleta(
                venta.getIdVenta(),
                numero,
                venta.getTotal()
        );
    }
}
