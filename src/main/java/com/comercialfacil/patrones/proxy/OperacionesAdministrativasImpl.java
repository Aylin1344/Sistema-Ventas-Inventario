/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.patrones.proxy;

import com.comercialfacil.dao.ProductoDAO;
import com.comercialfacil.modelo.Producto;
import com.comercialfacil.modelo.Usuario;
import com.comercialfacil.servicio.*;
import com.comercialfacil.patrones.facade.VentaFacade;
import com.comercialfacil.patrones.singleton.ConfiguracionSistema;
import java.sql.SQLException;

public class OperacionesAdministrativasImpl
        implements OperacionesAdministrativas {

    private final Usuario usuario;

    private final ProductoDAO productoDAO =
            new ProductoDAO();

    private final UsuarioService usuarioService =
            new UsuarioService();

    private final InventarioService inventarioService;

    private final VentaFacade ventaFacade;

    public OperacionesAdministrativasImpl(
            Usuario usuario, VentaFacade ventaFacade) {

        this.usuario = usuario;
        this.ventaFacade = ventaFacade;

        this.inventarioService =
                ventaFacade.getInventarioService();
    }

    private void validarProducto(Producto producto) {

        if (producto == null
                || producto.getNombre() == null
                || producto.getNombre().isBlank()
                || producto.getCodigo() == null
                || producto.getCodigo().isBlank()) {

            throw new IllegalArgumentException(
                    "Complete los datos del producto.");
        }

        if (producto.getPrecio() == null
                || producto.getPrecio().signum() <= 0
                || producto.getStock() < 0
                || producto.getStockMinimo() < 0) {

            throw new IllegalArgumentException(
                    "Precio o stock no valido.");
        }
    }

    @Override
    public boolean registrarProducto(Producto producto)
            throws SQLException {

        validarProducto(producto);

        // El stock se ingresara mediante inventario
        producto.setStock(0);

        return productoDAO.registrar(producto);
    }

    @Override
    public boolean actualizarProducto(Producto producto)
            throws SQLException {

        validarProducto(producto);

        return productoDAO.actualizar(producto);
    }

    @Override
    public boolean desactivarProducto(int idProducto)
            throws SQLException {

        return productoDAO.desactivar(idProducto);
    }

    @Override
    public boolean registrarUsuario(String nombre,
            String usuario, String contrasena, String rol)
            throws SQLException {

        return usuarioService.registrar(
                nombre, usuario, contrasena, rol);
    }

    @Override
    public void registrarEntrada(int idProducto,
            int cantidad, String motivo)
            throws SQLException {

        inventarioService.registrarEntrada(
                idProducto,
                cantidad,
                usuario.getIdUsuario(),
                motivo
        );
    }

    @Override
    public void registrarSalida(int idProducto,
            int cantidad, String motivo)
            throws SQLException {

        inventarioService.registrarSalida(
                idProducto,
                cantidad,
                usuario.getIdUsuario(),
                motivo
        );
    }

    @Override
    public void anularVenta(int idVenta)
            throws SQLException {

        ventaFacade.anularVenta(idVenta, usuario);
    }

    @Override
    public void actualizarConfiguracion(String nombre,
            String direccion, String moneda)
            throws SQLException {

        ConfiguracionSistema.getInstancia()
                .actualizarConfiguracion(
                        nombre, direccion, moneda);
    }
}
