/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.observer;

import com.comercialfacil.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class AlertaStock implements ObservadorInventario {

    private final List<String> alertas;

    public AlertaStock() {
        alertas = new ArrayList<>();
    }

    @Override
    public void actualizar(Producto producto) {

        String mensaje = "Stock bajo: "
                + producto.getNombre()
                + " | Disponible: "
                + producto.getStock()
                + " | Minimo: "
                + producto.getStockMinimo();

        alertas.add(mensaje);

        System.out.println("ALERTA: " + mensaje);
    }

    public List<String> getAlertas() {
        return List.copyOf(alertas);
    }

    public void limpiarAlertas() {
        alertas.clear();
    }
}