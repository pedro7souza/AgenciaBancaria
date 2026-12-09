/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Agencia;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AgenciaDao extends GenericoDAO<Agencia> {

    public void salvar(Agencia objAgencia) {
        String sql = "INSERT INTO agencia (id_banco, numero, nome_agencia, cidade, uf, telefone) VALUES (?, ?, ?, ?, ?, ?)";
        save(sql, objAgencia.getBanco().getIdBanco(), objAgencia.getNumero(), objAgencia.getNomeAgencia(),
                objAgencia.getCidade(), objAgencia.getUf(), objAgencia.getTelefone());
    }

    public void alterar(Agencia objAgencia) {
        String sql = "UPDATE agencia SET id_banco=?, numero=?, nome_agencia=?, cidade=?, uf=?, telefone=? WHERE id_agencia=?";
        save(sql, objAgencia.getBanco().getIdBanco(), objAgencia.getNumero(), objAgencia.getNomeAgencia(),
                objAgencia.getCidade(), objAgencia.getUf(), objAgencia.getTelefone(), objAgencia.getIdAgencia());
    }

    public void excluir(Agencia objAgencia) {
        String sql = "DELETE FROM agencia WHERE id_agencia=?";
        save(sql, objAgencia.getIdAgencia());
    }

    public List<Agencia> buscarTodasAgencias() {
        String sql = "SELECT * FROM agencia";
        return buscarTodos(sql, new AgenciaRowMapper());
    }

    public Agencia buscarAgenciaPorId(int id) {
        String sql = "SELECT * FROM agencia WHERE id_agencia=?";
        return buscarPorId(sql, new AgenciaRowMapper(), id);
    }

    private static class AgenciaRowMapper implements RowMapper<Agencia> {
        BancoDao bancoDao = new BancoDao();

        @Override
        public Agencia mapRow(ResultSet rs) throws SQLException {
            Agencia objAgencia = new Agencia();
            objAgencia.setIdAgencia(rs.getInt("id_agencia"));
            objAgencia.setBanco(bancoDao.buscarBancoPorId(rs.getInt("id_banco")));
            objAgencia.setNumero(rs.getString("numero"));
            objAgencia.setNomeAgencia(rs.getString("nome_agencia"));
            objAgencia.setCidade(rs.getString("cidade"));
            objAgencia.setUf(rs.getString("uf"));
            objAgencia.setTelefone(rs.getString("telefone"));
            return objAgencia;
        }
    }
}
