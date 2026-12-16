/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.modelo.DetalleVenta;
import com.comercialfacil.modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleVentaDAO {

    public void registrar(Connection cn, int idVenta,
        DetalleVenta detalle) throws SQLException {

    String sql = """
        INSERT INTO DetalleVenta
        (idVenta, idProducto, cantidad, precioUnitario)
        VALUES (?, ?, ?, ?)
        """;

    try (PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setInt(1, idVenta);
        ps.setInt(2,
                detalle.getProducto().getIdProducto());
        ps.setInt(3, detalle.getCantidad());
        ps.setBigDecimal(4, detalle.getPrecioUnitario());

        ps.executeUpdate();
    }
}

    public List<DetalleVenta> listarPorVenta(
            Connection cn, int idVenta) throws SQLException {

        List<DetalleVenta> lista = new ArrayList<>();

        String sql = """
            SELECT d.*, p.codigo, p.nombre, p.precio,
                   p.stock, p.stockMinimo, p.estado
            FROM DetalleVenta d
            INNER JOIN Producto p
                ON d.idProducto = p.idProducto
            WHERE d.idVenta = ?
            ORDER BY d.idProducto
            """;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idVenta);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Producto producto = new Producto(
                            rs.getInt("idProducto"),
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"),
                            rs.getInt("stockMinimo"),
                            rs.getBoolean("estado")
                    );

                    DetalleVenta detalle = new DetalleVenta(
                            rs.getInt("idDetalle"),
                            rs.getInt("idVenta"),
                            producto,
                            rs.getInt("cantidad"),
                            rs.getBigDecimal("precioUnitario")
                    );

                    lista.add(detalle);
                }
            }
        }

        return lista;
    }
}