/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.RecuperarSenha;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class RecuperarSenhaDao extends GenericoDAO<RecuperarSenha> {

    public void salvar(RecuperarSenha obj) {
        String sql = "INSERT INTO recuperar_senha (id_usuario, token, expiracao, utilizado) VALUES (?, ?, ?, ?)";
        save(sql, obj.getUsuario().getId(), obj.getToken(), Timestamp.valueOf(obj.getExpiracao()), obj.isUtilizado());
    }

    public RecuperarSenha buscarPorToken(String token) {
        String sql = "SELECT * FROM recuperar_senha WHERE token=?";
        return buscarPorId(sql, new RecuperarSenhaRowMapper(), token);
    }

    public void invalidarToken(String token) {
        String sql = "UPDATE recuperar_senha SET utilizado=TRUE WHERE token=?";
        save(sql, token);
    }

    private static class RecuperarSenhaRowMapper implements RowMapper<RecuperarSenha> {
        UsuarioDao usuarioDao = new UsuarioDao();

        @Override
        public RecuperarSenha mapRow(ResultSet rs) throws SQLException {
            RecuperarSenha obj = new RecuperarSenha();
            obj.setId(rs.getInt("id"));
            obj.setUsuario(usuarioDao.buscarPorId(rs.getInt("id_usuario")));
            obj.setToken(rs.getString("token"));
            if (rs.getTimestamp("expiracao") != null) {
                obj.setExpiracao(rs.getTimestamp("expiracao").toLocalDateTime());
            }
            obj.setUtilizado(rs.getBoolean("utilizado"));
            return obj;
        }
    }
}
