/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.modelo;

import java.math.BigDecimal;

public class Pago {

    private String metodoPago;
    private BigDecimal monto;
    private boolean confirmado;

    public Pago() {
    }

    public Pago(String metodoPago, BigDecimal monto) {
        this.metodoPago = metodoPago;
        this.monto = monto;
        this.confirmado = false;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public void setConfirmado(boolean confirmado) {
        this.confirmado = confirmado;
    }
}