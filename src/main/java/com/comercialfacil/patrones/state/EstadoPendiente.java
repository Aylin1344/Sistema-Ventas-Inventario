/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.state;

import com.comercialfacil.modelo.Venta;

public class EstadoPendiente implements EstadoVenta {

    @Override
    public void pagar(Venta venta) {

        if (venta.getDetalles().isEmpty()) {
            throw new IllegalStateException(
                    "La venta no contiene productos.");
        }

        venta.setEstado(new EstadoPagada());
    }

    @Override
    public void anular(Venta venta) {

        venta.setEstado(new EstadoAnulada());
    }

    @Override
    public boolean permiteModificar() {
        return true;
    }

    @Override
    public boolean requiereRestaurarStock() {
        return false;
    }

    @Override
    public String getNombre() {
        return "PENDIENTE";
    }
}