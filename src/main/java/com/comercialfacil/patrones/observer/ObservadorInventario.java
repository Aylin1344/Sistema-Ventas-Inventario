/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.observer;

import com.comercialfacil.modelo.Producto;

public interface ObservadorInventario {

    void actualizar(Producto producto);
}