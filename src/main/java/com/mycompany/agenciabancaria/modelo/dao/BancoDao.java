/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Banco;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BancoDao extends GenericoDAO<Banco> {

    public void salvar(Banco objBanco) {
        String sql = "INSERT INTO banco (codigo, nome, ispb) VALUES (?, ?, ?)";
        save(sql, objBanco.getCodigo(), objBanco.getNome(), objBanco.getIspb());
    }

    public void alterar(Banco objBanco) {
        String sql = "UPDATE banco SET codigo=?, nome=?, ispb=? WHERE id_banco=?";
        save(sql, objBanco.getCodigo(), objBanco.getNome(), objBanco.getIspb(), objBanco.getIdBanco());
    }

    public void excluir(Banco objBanco) {
        String sql = "DELETE FROM banco WHERE id_banco=?";
        save(sql, objBanco.getIdBanco());
    }

    public List<Banco> buscarTodosBancos() {
        String sql = "SELECT * FROM banco";
        return buscarTodos(sql, new BancoRowMapper());
    }

    public Banco buscarBancoPorId(int id) {
        String sql = "SELECT * FROM banco WHERE id_banco=?";
        return buscarPorId(sql, new BancoRowMapper(), id);
    }

    private static class BancoRowMapper implements RowMapper<Banco> {
        @Override
        public Banco mapRow(ResultSet rs) throws SQLException {
            Banco objBanco = new Banco();
            objBanco.setIdBanco(rs.getInt("id_banco"));
            objBanco.setCodigo(rs.getString("codigo"));
            objBanco.setNome(rs.getString("nome"));
            objBanco.setIspb(rs.getString("ispb"));
            return objBanco;
        }
    }
}
