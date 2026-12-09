/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "INSERT INTO funcionario (id_agencia, nome, cpf, cargo, salario, data_admissao) VALUES (?, ?, ?, ?, ?, ?)";
        save(sql, objFuncionario.getAgencia().getIdAgencia(), objFuncionario.getNome(),
                objFuncionario.getCpf(), objFuncionario.getCargo(), objFuncionario.getSalario(),
                objFuncionario.getDataAdmissao());
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "UPDATE funcionario SET id_agencia=?, nome=?, cpf=?, cargo=?, salario=?, data_admissao=? WHERE id_funcionario=?";
        save(sql, objFuncionario.getAgencia().getIdAgencia(), objFuncionario.getNome(),
                objFuncionario.getCpf(), objFuncionario.getCargo(), objFuncionario.getSalario(),
                objFuncionario.getDataAdmissao(), objFuncionario.getIdFuncionario());
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "DELETE FROM funcionario WHERE id_funcionario=?";
        save(sql, objFuncionario.getIdFuncionario());
    }

    public List<Funcionario> buscarTodosFuncionarios() {
        String sql = "SELECT * FROM funcionario";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        String sql = "SELECT * FROM funcionario WHERE id_funcionario=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {

        AgenciaDao agenciaDao = new AgenciaDao();

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setIdFuncionario(rs.getInt("id_funcionario"));
            objFuncionario.setAgencia(agenciaDao.buscarAgenciaPorId(rs.getInt("id_agencia")));
            objFuncionario.setNome(rs.getString("nome"));
            objFuncionario.setCpf(rs.getString("cpf"));
            objFuncionario.setCargo(rs.getString("cargo"));
            objFuncionario.setSalario(rs.getDouble("salario"));
            if (rs.getDate("data_admissao") != null) {
                objFuncionario.setDataAdmissao(rs.getDate("data_admissao").toLocalDate());
            }
            return objFuncionario;
        }
    }
}
