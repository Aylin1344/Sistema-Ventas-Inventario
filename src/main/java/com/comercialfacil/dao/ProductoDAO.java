/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // Registrar producto
    public boolean registrar(Producto producto)
            throws SQLException {

        String sql = """
            INSERT INTO Producto
            (codigo, nombre, precio, stock, stockMinimo, estado)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setBigDecimal(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getStockMinimo());
            ps.setBoolean(6, producto.isEstado());

            return ps.executeUpdate() > 0;
        }
    }

    // Listar todos los productos
    public List<Producto> listar() throws SQLException {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM Producto ORDER BY nombre";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirProducto(rs));
            }
        }

        return lista;
    }

    // Listar productos activos
    public List<Producto> listarActivos()
            throws SQLException {

        List<Producto> lista = new ArrayList<>();

        String sql = """
            SELECT * FROM Producto
            WHERE estado = TRUE
            ORDER BY nombre
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirProducto(rs));
            }
        }

        return lista;
    }

    // Buscar producto por ID
    public Producto buscarPorId(int idProducto)
            throws SQLException {

        String sql = """
            SELECT * FROM Producto WHERE idProducto = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirProducto(rs);
                }
            }
        }

        return null;
    }

    // Buscar producto por codigo
    public Producto buscarPorCodigo(String codigo)
            throws SQLException {

        String sql = """
            SELECT * FROM Producto WHERE codigo = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirProducto(rs);
                }
            }
        }

        return null;
    }

    // Actualizar informacion del producto
    public boolean actualizar(Producto producto)
            throws SQLException {

        String sql = """
            UPDATE Producto
            SET codigo = ?, nombre = ?, precio = ?,
                stockMinimo = ?, estado = ?
            WHERE idProducto = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setBigDecimal(3, producto.getPrecio());
            ps.setInt(4, producto.getStockMinimo());
            ps.setBoolean(5, producto.isEstado());
            ps.setInt(6, producto.getIdProducto());

            return ps.executeUpdate() > 0;
        }
    }

    // Desactivar producto
    public boolean desactivar(int idProducto)
            throws SQLException {

        String sql = """
            UPDATE Producto SET estado = FALSE
            WHERE idProducto = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            return ps.executeUpdate() > 0;
        }
    }

    // Descontar stock dentro de una transaccion
    public boolean descontarStock(Connection cn,
            int idProducto, int cantidad)
            throws SQLException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "Cantidad no valida.");
        }

        String sql = """
            UPDATE Producto
            SET stock = stock - ?
            WHERE idProducto = ?
            AND stock >= ?
            AND estado = TRUE
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            ps.setInt(3, cantidad);

            return ps.executeUpdate() > 0;
        }
    }

    // Aumentar o restaurar stock
    public boolean aumentarStock(Connection cn,
            int idProducto, int cantidad)
            throws SQLException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "Cantidad no valida.");
        }

        String sql = """
            UPDATE Producto
            SET stock = stock + ?
            WHERE idProducto = ?
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);

            return ps.executeUpdate() > 0;
        }
    }

    // Listar productos con stock bajo
    public List<Producto> listarStockBajo()
            throws SQLException {

        List<Producto> lista = new ArrayList<>();

        String sql = """
            SELECT * FROM Producto
            WHERE stock <= stockMinimo
            AND estado = TRUE
            ORDER BY stock
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirProducto(rs));
            }
        }

        return lista;
    }

    // Convertir registro SQL en objeto Producto
    private Producto convertirProducto(ResultSet rs)
            throws SQLException {

        return new Producto(
                rs.getInt("idProducto"),
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getBigDecimal("precio"),
                rs.getInt("stock"),
                rs.getInt("stockMinimo"),
                rs.getBoolean("estado")
        );
    }
}