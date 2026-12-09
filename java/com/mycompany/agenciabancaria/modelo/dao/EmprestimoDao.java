/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Emprestimo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EmprestimoDao extends GenericoDAO<Emprestimo> {

    public void salvar(Emprestimo objEmprestimo) {
        String sql = "INSERT INTO emprestimo (id_cliente, id_conta, valor, taxa_juros, parcelas, data_contratacao, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        save(sql, objEmprestimo.getCliente().getIdCliente(), objEmprestimo.getConta().getIdConta(),
                objEmprestimo.getValor(), objEmprestimo.getTaxaJuros(), objEmprestimo.getParcelas(),
                objEmprestimo.getDataContratacao(), objEmprestimo.getStatus());
    }

    public void alterar(Emprestimo objEmprestimo) {
        String sql = "UPDATE emprestimo SET id_cliente=?, id_conta=?, valor=?, taxa_juros=?, parcelas=?, data_contratacao=?, status=? WHERE id_emprestimo=?";
        save(sql, objEmprestimo.getCliente().getIdCliente(), objEmprestimo.getConta().getIdConta(),
                objEmprestimo.getValor(), objEmprestimo.getTaxaJuros(), objEmprestimo.getParcelas(),
                objEmprestimo.getDataContratacao(), objEmprestimo.getStatus(), objEmprestimo.getIdEmprestimo());
    }

    public void excluir(Emprestimo objEmprestimo) {
        String sql = "DELETE FROM emprestimo WHERE id_emprestimo=?";
        save(sql, objEmprestimo.getIdEmprestimo());
    }

    public List<Emprestimo> buscarTodosEmprestimos() {
        String sql = "SELECT * FROM emprestimo";
        return buscarTodos(sql, new EmprestimoRowMapper());
    }

    public Emprestimo buscarEmprestimoPorId(int id) {
        String sql = "SELECT * FROM emprestimo WHERE id_emprestimo=?";
        return buscarPorId(sql, new EmprestimoRowMapper(), id);
    }

    private static class EmprestimoRowMapper implements RowMapper<Emprestimo> {

        ClienteDao clienteDao = new ClienteDao();
        ContaDao contaDao = new ContaDao();

        @Override
        public Emprestimo mapRow(ResultSet rs) throws SQLException {
            Emprestimo objEmprestimo = new Emprestimo();
            objEmprestimo.setIdEmprestimo(rs.getInt("id_emprestimo"));
            objEmprestimo.setCliente(clienteDao.buscarClientePorId(rs.getInt("id_cliente")));
            objEmprestimo.setConta(contaDao.buscarContaPorId(rs.getInt("id_conta")));
            objEmprestimo.setValor(rs.getDouble("valor"));
            objEmprestimo.setTaxaJuros(rs.getDouble("taxa_juros"));
            objEmprestimo.setParcelas(rs.getInt("parcelas"));
            if (rs.getDate("data_contratacao") != null) {
                objEmprestimo.setDataContratacao(rs.getDate("data_contratacao").toLocalDate());
            }
            objEmprestimo.setStatus(rs.getString("status"));
            return objEmprestimo;
        }
    }
}
