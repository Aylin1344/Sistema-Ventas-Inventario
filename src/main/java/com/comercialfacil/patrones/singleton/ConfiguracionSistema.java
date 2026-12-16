/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.singleton;

import com.comercialfacil.dao.ConfiguracionDAO;
import java.sql.SQLException;

public class ConfiguracionSistema {

    private static ConfiguracionSistema instancia;

    private String nombreComercio;
    private String direccion;
    private String moneda;

    private final ConfiguracionDAO dao;

    private ConfiguracionSistema() throws SQLException {

        dao = new ConfiguracionDAO();
        cargarConfiguracion();
    }

    public static synchronized ConfiguracionSistema getInstancia()
            throws SQLException {

        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }

        return instancia;
    }

    public synchronized void cargarConfiguracion()
            throws SQLException {

        String[] datos = dao.obtenerConfiguracion();

        nombreComercio = datos[0];
        direccion = datos[1];
        moneda = datos[2];
    }

    public synchronized void actualizarConfiguracion(
            String nombre, String direccion, String moneda)
            throws SQLException {

        if (nombre == null || nombre.isBlank()
                || direccion == null || direccion.isBlank()
                || moneda == null || moneda.isBlank()) {

            throw new IllegalArgumentException(
                    "Complete todos los campos.");
        }

        if (dao.actualizar(nombre.trim(),
                direccion.trim(), moneda.trim())) {

            this.nombreComercio = nombre.trim();
            this.direccion = direccion.trim();
            this.moneda = moneda.trim();

        } else {
            throw new SQLException(
                    "No se pudo actualizar la configuracion.");
        }
    }

    public synchronized String getNombreComercio() {
        return nombreComercio;
    }

    public synchronized String getDireccion() {
        return direccion;
    }

    public synchronized String getMoneda() {
        return moneda;
    }
}