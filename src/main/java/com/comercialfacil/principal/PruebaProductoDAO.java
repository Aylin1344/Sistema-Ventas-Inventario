/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.principal;

import com.comercialfacil.dao.ProductoDAO;
import com.comercialfacil.modelo.Producto;
import java.sql.SQLException;

public class PruebaProductoDAO {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        try {

            System.out.println("==========================");
            System.out.println(" PRODUCTOS REGISTRADOS");
            System.out.println("==========================");

            for (Producto p : dao.listar()) {

                System.out.println(
                        p.getCodigo() + " | "
                        + p.getNombre() + " | S/ "
                        + p.getPrecio() + " | Stock: "
                        + p.getStock()
                );
            }

            System.out.println();
            System.out.println("==========================");
            System.out.println(" PRODUCTOS CON STOCK BAJO");
            System.out.println("==========================");

            for (Producto p : dao.listarStockBajo()) {

                System.out.println(
                        p.getNombre()
                        + " | Stock actual: "
                        + p.getStock()
                        + " | Stock minimo: "
                        + p.getStockMinimo()
                );
            }

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
