/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.factory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Comprobante {

    private int idComprobante;
    private int idVenta;
    private String numero;
    private LocalDateTime fecha;
    private BigDecimal total;

    public Comprobante(int idVenta, String numero,
            BigDecimal total) {

        this.idVenta = idVenta;
        this.numero = numero;
        this.total = total;
        this.fecha = LocalDateTime.now();
    }

    public abstract String getTipo();

    public int getIdComprobante() {
        return idComprobante;
    }

    public void setIdComprobante(int idComprobante) {
        this.idComprobante = idComprobante;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public String getNumero() {
        return numero;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String generarContenido() {

        return getTipo() + " SIMULADA\n"
                + "Numero: " + numero + "\n"
                + "Venta: " + idVenta + "\n"
                + "Fecha: " + fecha + "\n"
                + "Total: S/ " + total + "\n"
                + "Sin validez tributaria.";
    }
}
