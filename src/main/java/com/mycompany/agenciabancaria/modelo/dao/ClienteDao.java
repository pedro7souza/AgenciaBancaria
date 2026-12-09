/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClienteDao extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO cliente (nome, cpf, email, telefone, cidade, renda_mensal, data_cadastro) VALUES (?, ?, ?, ?, ?, ?, ?)";
        save(sql, objCliente.getNome(), objCliente.getCpf(), objCliente.getEmail(),
                objCliente.getTelefone(), objCliente.getCidade(), objCliente.getRendaMensal(),
                objCliente.getDataCadastro());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE cliente SET nome=?, cpf=?, email=?, telefone=?, cidade=?, renda_mensal=?, data_cadastro=? WHERE id_cliente=?";
        save(sql, objCliente.getNome(), objCliente.getCpf(), objCliente.getEmail(),
                objCliente.getTelefone(), objCliente.getCidade(), objCliente.getRendaMensal(),
                objCliente.getDataCadastro(), objCliente.getIdCliente());
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente=?";
        save(sql, objCliente.getIdCliente());
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "SELECT * FROM cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT * FROM cliente WHERE id_cliente=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();
            objCliente.setIdCliente(rs.getInt("id_cliente"));
            objCliente.setNome(rs.getString("nome"));
            objCliente.setCpf(rs.getString("cpf"));
            objCliente.setEmail(rs.getString("email"));
            objCliente.setTelefone(rs.getString("telefone"));
            objCliente.setCidade(rs.getString("cidade"));
            objCliente.setRendaMensal(rs.getDouble("renda_mensal"));
            if (rs.getDate("data_cadastro") != null) {
                objCliente.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());
            }
            return objCliente;
        }
    }
}
