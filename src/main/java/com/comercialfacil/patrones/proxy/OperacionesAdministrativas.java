/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.proxy;

import com.comercialfacil.modelo.Producto;
import java.sql.SQLException;

public interface OperacionesAdministrativas {

    boolean registrarProducto(Producto producto)
            throws SQLException;

    boolean actualizarProducto(Producto producto)
            throws SQLException;

    boolean desactivarProducto(int idProducto)
            throws SQLException;

    boolean registrarUsuario(String nombre,
            String usuario, String contrasena, String rol)
            throws SQLException;

    void registrarEntrada(int idProducto,
            int cantidad, String motivo)
            throws SQLException;

    void registrarSalida(int idProducto,
            int cantidad, String motivo)
            throws SQLException;

    void anularVenta(int idVenta)
            throws SQLException;

    void actualizarConfiguracion(String nombre,
            String direccion, String moneda)
            throws SQLException;
}