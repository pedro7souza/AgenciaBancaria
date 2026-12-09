/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UsuarioDao extends GenericoDAO<Usuario> {

    public void salvar(Usuario objUsuario) {
        String sql = "INSERT INTO usuario (nomeusuario, senhahash, email) VALUES (?, ?, ?)";
        save(sql, objUsuario.getNomeUsuario(), objUsuario.getSenhaHash(), objUsuario.getEmail());
    }

    public void atualizarSenha(int idUsuario, String novaSenhaHash) {
        String sql = "UPDATE usuario SET senhahash=? WHERE id=?";
        save(sql, novaSenhaHash, idUsuario);
    }

    public Usuario buscarPorNomeUsuario(String nomeUsuario) {
        String sql = "SELECT * FROM usuario WHERE nomeusuario=?";
        return buscarPorId(sql, new UsuarioRowMapper(), nomeUsuario);
    }

    public Usuario buscarPorEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email=?";
        return buscarPorId(sql, new UsuarioRowMapper(), email);
    }

    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id=?";
        return buscarPorId(sql, new UsuarioRowMapper(), id);
    }

    public List<Usuario> buscarTodosUsuarios() {
        String sql = "SELECT * FROM usuario";
        return buscarTodos(sql, new UsuarioRowMapper());
    }

    private static class UsuarioRowMapper implements RowMapper<Usuario> {
        @Override
        public Usuario mapRow(ResultSet rs) throws SQLException {
            Usuario objUsuario = new Usuario();
            objUsuario.setId(rs.getInt("id"));
            objUsuario.setNomeUsuario(rs.getString("nomeusuario"));
            objUsuario.setSenhaHash(rs.getString("senhahash"));
            objUsuario.setEmail(rs.getString("email"));
            return objUsuario;
        }
    }
}
