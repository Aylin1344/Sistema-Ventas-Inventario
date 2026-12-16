/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.comercialfacil.servicio;

import com.comercialfacil.dao.UsuarioDAO;
import com.comercialfacil.modelo.Usuario;
import java.sql.SQLException;
import java.nio.charset.StandardCharsets;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        usuarioDAO = new UsuarioDAO();
    }

    // Registrar usuario con contrasena protegida
    public boolean registrar(String nombre,
            String usuario, String contrasena,
            String rol) throws SQLException {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "Ingrese el nombre completo.");
        }

        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "Ingrese un nombre de usuario.");
        }

        if (contrasena == null || contrasena.length() < 8
                || contrasena.getBytes(
                        StandardCharsets.UTF_8).length > 72) {

            throw new IllegalArgumentException(
                    "Contrasena de longitud no valida.");
        }

        if (!"ADMINISTRADOR".equals(rol)
                && !"VENDEDOR".equals(rol)) {

            throw new IllegalArgumentException(
                    "Rol no valido.");
        }

        if (usuarioDAO.buscarPorUsuario(usuario.trim()) != null) {

            throw new IllegalArgumentException(
                    "El nombre de usuario ya existe.");
        }

        String hash = BCrypt.hashpw(
                contrasena, BCrypt.gensalt(12));

        Usuario nuevo = new Usuario(
                0,
                nombre.trim(),
                usuario.trim(),
                hash,
                rol,
                true
        );

        return usuarioDAO.registrar(nuevo);
    }

    // Iniciar sesion
    public Usuario iniciarSesion(String usuario,
            String contrasena) throws SQLException {

        if (usuario == null || usuario.isBlank()
                || contrasena == null
                || contrasena.isBlank()) {

            throw new IllegalArgumentException(
                    "Complete todos los campos.");
        }

        Usuario encontrado =
                usuarioDAO.buscarPorUsuario(usuario.trim());

        if (encontrado == null || !encontrado.isEstado()) {

            return null;
        }

        if (BCrypt.checkpw(contrasena,
                encontrado.getContrasenaHash())) {

            return encontrado;
        }

        return null;
    }
}