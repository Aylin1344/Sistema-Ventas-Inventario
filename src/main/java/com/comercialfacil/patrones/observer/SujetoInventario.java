/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.comercialfacil.patrones.observer;

import com.comercialfacil.modelo.Producto;

public interface SujetoInventario {

    void agregarObservador(ObservadorInventario observador);

    void eliminarObservador(ObservadorInventario observador);

    void notificarObservadores(Producto producto);
}
