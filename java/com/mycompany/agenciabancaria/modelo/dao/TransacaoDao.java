/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Transacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

public class TransacaoDao extends GenericoDAO<Transacao> {

    public void salvar(Transacao objTransacao) {
        String sql = "INSERT INTO transacao (id_conta_origem, id_conta_destino, tipo, valor, descricao, data_transacao) VALUES (?, ?, ?, ?, ?, ?)";
        
        Timestamp ts = objTransacao.getDataTransacao() != null ? Timestamp.valueOf(objTransacao.getDataTransacao()) : null;
        
        save(sql, 
                objTransacao.getContaOrigem().getIdConta(),
                objTransacao.getContaDestino().getIdConta(),
                objTransacao.getTipo(),
                objTransacao.getValor(),
                objTransacao.getDescricao(),
                ts
        );
    }

    public void alterar(Transacao objTransacao) {
        String sql = "UPDATE transacao SET id_conta_origem=?, id_conta_destino=?, tipo=?, valor=?, descricao=?, data_transacao=? WHERE id_transacao=?";
        
        Timestamp ts = objTransacao.getDataTransacao() != null ? Timestamp.valueOf(objTransacao.getDataTransacao()) : null;

        save(sql, 
                objTransacao.getContaOrigem().getIdConta(),
                objTransacao.getContaDestino().getIdConta(),
                objTransacao.getTipo(),
                objTransacao.getValor(),
                objTransacao.getDescricao(),
                ts,
                objTransacao.getIdTransacao()
        );
    }

    public void excluir(Transacao objTransacao) {
        String sql = "DELETE FROM transacao WHERE id_transacao=?";
        save(sql, objTransacao.getIdTransacao());
    }

    public List<Transacao> buscarTodasTransacoes() {
        String sql = "SELECT * FROM transacao";
        return buscarTodos(sql, new TransacaoRowMapper());
    }

    public Transacao buscarTransacaoPorId(int id) {
        String sql = "SELECT * FROM transacao WHERE id_transacao=?";
        return buscarPorId(sql, new TransacaoRowMapper(), id);
    }

    private static class TransacaoRowMapper implements RowMapper<Transacao> {

        ContaDao contaDao = new ContaDao(); 

        @Override
        public Transacao mapRow(ResultSet rs) throws SQLException {
            Transacao objTransacao = new Transacao();

            objTransacao.setIdTransacao(rs.getInt("id_transacao"));
            
            objTransacao.setContaOrigem(contaDao.buscarContaPorId(rs.getInt("id_conta_origem")));
            objTransacao.setContaDestino(contaDao.buscarContaPorId(rs.getInt("id_conta_destino")));
            
            objTransacao.setTipo(rs.getString("tipo"));
            objTransacao.setValor(rs.getBigDecimal("valor"));
            objTransacao.setDescricao(rs.getString("descricao"));
            
            Timestamp ts = rs.getTimestamp("data_transacao");
            if (ts != null) {
                objTransacao.setDataTransacao(ts.toLocalDateTime());
            }

            System.out.println("Mapeando o objeto: " + objTransacao.toString());
            return objTransacao;
        }
    }
}
