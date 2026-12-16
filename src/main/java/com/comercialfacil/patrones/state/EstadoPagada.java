/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.state;

import com.comercialfacil.modelo.Venta;

public class EstadoPagada implements EstadoVenta {

    @Override
    public void pagar(Venta venta) {

        throw new IllegalStateException(
                "La venta ya se encuentra pagada.");
    }

    @Override
    public void anular(Venta venta) {

        venta.setEstado(new EstadoAnulada());
    }

    @Override
    public boolean permiteModificar() {
        return false;
    }

    @Override
    public boolean requiereRestaurarStock() {
        return true;
    }

    @Override
    public String getNombre() {
        return "PAGADA";
    }
}