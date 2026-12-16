/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.dao;

import com.comercialfacil.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // Registrar usuario
    public boolean registrar(Usuario usuario)
            throws SQLException {

        String sql = """
            INSERT INTO Usuario
            (nombre, usuario, contrasenaHash, rol, estado)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getUsuario());
            ps.setString(3, usuario.getContrasenaHash());
            ps.setString(4, usuario.getRol());
            ps.setBoolean(5, usuario.isEstado());

            return ps.executeUpdate() > 0;
        }
    }

    // Buscar usuario por nombre de acceso
    public Usuario buscarPorUsuario(String usuario)
            throws SQLException {

        String sql = """
            SELECT * FROM Usuario WHERE usuario = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirUsuario(rs);
                }
            }
        }

        return null;
    }

    // Listar usuarios
    public List<Usuario> listar() throws SQLException {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM Usuario";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(convertirUsuario(rs));
            }
        }

        return lista;
    }

    // Actualizar datos del usuario
    public boolean actualizar(Usuario usuario)
            throws SQLException {

        String sql = """
            UPDATE Usuario
            SET nombre = ?, usuario = ?, rol = ?, estado = ?
            WHERE idUsuario = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getUsuario());
            ps.setString(3, usuario.getRol());
            ps.setBoolean(4, usuario.isEstado());
            ps.setInt(5, usuario.getIdUsuario());

            return ps.executeUpdate() > 0;
        }
    }

    // Desactivar usuario
    public boolean desactivar(int idUsuario)
            throws SQLException {

        String sql = """
            UPDATE Usuario SET estado = FALSE
            WHERE idUsuario = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    // Convertir un registro SQL en un objeto Usuario
    private Usuario convertirUsuario(ResultSet rs)
            throws SQLException {

        return new Usuario(
                rs.getInt("idUsuario"),
                rs.getString("nombre"),
                rs.getString("usuario"),
                rs.getString("contrasenaHash"),
                rs.getString("rol"),
                rs.getBoolean("estado")
        );
    }
}