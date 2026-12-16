/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.factory;

import java.math.BigDecimal;

public class Boleta extends Comprobante {

    public Boleta(int idVenta, String numero,
            BigDecimal total) {

        super(idVenta, numero, total);
    }

    @Override
    public String getTipo() {
        return "BOLETA";
    }
}
