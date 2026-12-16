/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.state;

import com.comercialfacil.modelo.Venta;

public interface EstadoVenta {

    void pagar(Venta venta);

    void anular(Venta venta);

    boolean permiteModificar();

    boolean requiereRestaurarStock();

    String getNombre();
}
