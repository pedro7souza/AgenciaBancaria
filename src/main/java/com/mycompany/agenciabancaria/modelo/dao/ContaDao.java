/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Conta;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ContaDao extends GenericoDAO<Conta> {

    public void salvar(Conta objConta) {
        String sql = "INSERT INTO conta (id_cliente, id_agencia, numero, tipo, saldo, limite_cheque, status, data_abertura) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        save(sql, objConta.getCliente().getIdCliente(), objConta.getAgencia().getIdAgencia(),
                objConta.getNumero(), objConta.getTipo(), objConta.getSaldo(),
                objConta.getLimiteCheque(), objConta.getStatus(), objConta.getDataAbertura());
    }

    public void alterar(Conta objConta) {
        String sql = "UPDATE conta SET id_cliente=?, id_agencia=?, numero=?, tipo=?, saldo=?, limite_cheque=?, status=?, data_abertura=? WHERE id_conta=?";
        save(sql, objConta.getCliente().getIdCliente(), objConta.getAgencia().getIdAgencia(),
                objConta.getNumero(), objConta.getTipo(), objConta.getSaldo(),
                objConta.getLimiteCheque(), objConta.getStatus(), objConta.getDataAbertura(),
                objConta.getIdConta());
    }

    public void excluir(Conta objConta) {
        String sql = "DELETE FROM conta WHERE id_conta=?";
        save(sql, objConta.getIdConta());
    }

    public List<Conta> buscarTodasContas() {
        String sql = "SELECT * FROM conta";
        return buscarTodos(sql, new ContaRowMapper());
    }

    public Conta buscarContaPorId(int id) {
        String sql = "SELECT * FROM conta WHERE id_conta=?";
        return buscarPorId(sql, new ContaRowMapper(), id);
    }

    private static class ContaRowMapper implements RowMapper<Conta> {

        ClienteDao clienteDao = new ClienteDao();
        AgenciaDao agenciaDao = new AgenciaDao();

        @Override
        public Conta mapRow(ResultSet rs) throws SQLException {
            Conta objConta = new Conta();
            objConta.setIdConta(rs.getInt("id_conta"));
            objConta.setCliente(clienteDao.buscarClientePorId(rs.getInt("id_cliente")));
            objConta.setAgencia(agenciaDao.buscarAgenciaPorId(rs.getInt("id_agencia")));
            objConta.setNumero(rs.getString("numero"));
            objConta.setTipo(rs.getString("tipo"));
            objConta.setSaldo(rs.getDouble("saldo"));
            objConta.setLimiteCheque(rs.getDouble("limite_cheque"));
            objConta.setStatus(rs.getString("status"));
            if (rs.getDate("data_abertura") != null) {
                objConta.setDataAbertura(rs.getDate("data_abertura").toLocalDate());
            }
            return objConta;
        }
    }
}
