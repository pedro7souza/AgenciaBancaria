/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Cartao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CartaoDao extends GenericoDAO<Cartao> {

    public void salvar(Cartao objCartao) {
        String sql = "INSERT INTO cartao (id_conta, numero, tipo, bandeira, limite_credito, validade, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        save(sql, objCartao.getConta().getIdConta(), objCartao.getNumero(), objCartao.getTipo(),
                objCartao.getBandeira(), objCartao.getLimiteCredito(), objCartao.getValidade(),
                objCartao.getStatus());
    }

    public void alterar(Cartao objCartao) {
        String sql = "UPDATE cartao SET id_conta=?, numero=?, tipo=?, bandeira=?, limite_credito=?, validade=?, status=? WHERE id_cartao=?";
        save(sql, objCartao.getConta().getIdConta(), objCartao.getNumero(), objCartao.getTipo(),
                objCartao.getBandeira(), objCartao.getLimiteCredito(), objCartao.getValidade(),
                objCartao.getStatus(), objCartao.getIdCartao());
    }

    public void excluir(Cartao objCartao) {
        String sql = "DELETE FROM cartao WHERE id_cartao=?";
        save(sql, objCartao.getIdCartao());
    }

    public List<Cartao> buscarTodosCartoes() {
        String sql = "SELECT * FROM cartao";
        return buscarTodos(sql, new CartaoRowMapper());
    }

    public Cartao buscarCartaoPorId(int id) {
        String sql = "SELECT * FROM cartao WHERE id_cartao=?";
        return buscarPorId(sql, new CartaoRowMapper(), id);
    }

    private static class CartaoRowMapper implements RowMapper<Cartao> {

        ContaDao contaDao = new ContaDao();

        @Override
        public Cartao mapRow(ResultSet rs) throws SQLException {
            Cartao objCartao = new Cartao();
            objCartao.setIdCartao(rs.getInt("id_cartao"));
            objCartao.setConta(contaDao.buscarContaPorId(rs.getInt("id_conta")));
            objCartao.setNumero(rs.getString("numero"));
            objCartao.setTipo(rs.getString("tipo"));
            objCartao.setBandeira(rs.getString("bandeira"));
            objCartao.setLimiteCredito(rs.getDouble("limite_credito"));
            if (rs.getDate("validade") != null) {
                objCartao.setValidade(rs.getDate("validade").toLocalDate());
            }
            objCartao.setStatus(rs.getString("status"));
            return objCartao;
        }
    }
}
