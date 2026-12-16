/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.proxy;

import com.comercialfacil.dao.UsuarioDAO;
import com.comercialfacil.modelo.Producto;
import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.patrones.facade.VentaFacade;
import java.sql.SQLException;

public class ProxyAdministrativo
        implements OperacionesAdministrativas {

    private final Usuario usuario;

    private final OperacionesAdministrativasImpl operaciones;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public ProxyAdministrativo(Usuario usuario,
            VentaFacade ventaFacade) {

        this.usuario = usuario;

        operaciones = new OperacionesAdministrativasImpl(
                usuario, ventaFacade);
    }

    private void verificarPermiso() throws SQLException {

        if (usuario == null) {

            throw new SecurityException(
                    "Debe iniciar sesion.");
        }

        Usuario actual = usuarioDAO.buscarPorUsuario(
                usuario.getUsuario());

        if (actual == null
                || actual.getIdUsuario() != usuario.getIdUsuario()
                || !actual.esAdministrador()) {

            throw new SecurityException(
                    "Acceso denegado. Se requiere administrador.");
        }
    }

    @Override
    public boolean registrarProducto(Producto producto)
            throws SQLException {

        verificarPermiso();

        return operaciones.registrarProducto(producto);
    }

    @Override
    public boolean actualizarProducto(Producto producto)
            throws SQLException {

        verificarPermiso();

        return operaciones.actualizarProducto(producto);
    }

    @Override
    public boolean desactivarProducto(int idProducto)
            throws SQLException {

        verificarPermiso();

        return operaciones.desactivarProducto(idProducto);
    }

    @Override
    public boolean registrarUsuario(String nombre,
            String usuario, String contrasena, String rol)
            throws SQLException {

        verificarPermiso();

        return operaciones.registrarUsuario(
                nombre, usuario, contrasena, rol);
    }

    @Override
    public void registrarEntrada(int idProducto,
            int cantidad, String motivo)
            throws SQLException {

        verificarPermiso();

        operaciones.registrarEntrada(
                idProducto, cantidad, motivo);
    }

    @Override
    public void registrarSalida(int idProducto,
            int cantidad, String motivo)
            throws SQLException {

        verificarPermiso();

        operaciones.registrarSalida(
                idProducto, cantidad, motivo);
    }

    @Override
    public void anularVenta(int idVenta)
            throws SQLException {

        verificarPermiso();

        operaciones.anularVenta(idVenta);
    }

    @Override
    public void actualizarConfiguracion(String nombre,
            String direccion, String moneda)
            throws SQLException {

        verificarPermiso();

        operaciones.actualizarConfiguracion(
                nombre, direccion, moneda);
    }
}