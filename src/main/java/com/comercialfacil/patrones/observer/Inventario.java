/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.observer;

import com.comercialfacil.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class Inventario implements SujetoInventario {

    private final List<ObservadorInventario> observadores;

    public Inventario() {
        observadores = new ArrayList<>();
    }

    @Override
    public void agregarObservador(
            ObservadorInventario observador) {

        if (observador != null
                && !observadores.contains(observador)) {

            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(
            ObservadorInventario observador) {

        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(Producto producto) {

        for (ObservadorInventario observador
                : List.copyOf(observadores)) {

            observador.actualizar(producto);
        }
    }

    public void verificarStock(Producto producto) {

        if (producto != null && producto.tieneStockBajo()) {

            notificarObservadores(producto);
        }
    }
}