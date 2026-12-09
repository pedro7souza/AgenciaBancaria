/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import com.mycompany.agenciabancaria.modelo.entidade.Beneficiario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BeneficiarioDao extends GenericoDAO<Beneficiario> {

    public void salvar(Beneficiario objBeneficiario) {
        String sql = "INSERT INTO beneficiario (id_cliente, nome_favorecido, cpf_cnpj, chave_pix, banco_destino) VALUES (?, ?, ?, ?, ?)";
        save(sql, objBeneficiario.getCliente().getIdCliente(), objBeneficiario.getNomeFavorecido(),
                objBeneficiario.getCpfCnpj(), objBeneficiario.getChavePix(), objBeneficiario.getBancoDestino());
    }

    public void alterar(Beneficiario objBeneficiario) {
        String sql = "UPDATE beneficiario SET id_cliente=?, nome_favorecido=?, cpf_cnpj=?, chave_pix=?, banco_destino=? WHERE id_beneficiario=?";
        save(sql, objBeneficiario.getCliente().getIdCliente(), objBeneficiario.getNomeFavorecido(),
                objBeneficiario.getCpfCnpj(), objBeneficiario.getChavePix(), objBeneficiario.getBancoDestino(),
                objBeneficiario.getIdBeneficiario());
    }

    public void excluir(Beneficiario objBeneficiario) {
        String sql = "DELETE FROM beneficiario WHERE id_beneficiario=?";
        save(sql, objBeneficiario.getIdBeneficiario());
    }

    public List<Beneficiario> buscarTodosBeneficiarios() {
        String sql = "SELECT * FROM beneficiario";
        return buscarTodos(sql, new BeneficiarioRowMapper());
    }

    public Beneficiario buscarBeneficiarioPorId(int id) {
        String sql = "SELECT * FROM beneficiario WHERE id_beneficiario=?";
        return buscarPorId(sql, new BeneficiarioRowMapper(), id);
    }

    private static class BeneficiarioRowMapper implements RowMapper<Beneficiario> {

        ClienteDao clienteDao = new ClienteDao();

        @Override
        public Beneficiario mapRow(ResultSet rs) throws SQLException {
            Beneficiario objBeneficiario = new Beneficiario();
            objBeneficiario.setIdBeneficiario(rs.getInt("id_beneficiario"));
            objBeneficiario.setCliente(clienteDao.buscarClientePorId(rs.getInt("id_cliente")));
            objBeneficiario.setNomeFavorecido(rs.getString("nome_favorecido"));
            objBeneficiario.setCpfCnpj(rs.getString("cpf_cnpj"));
            objBeneficiario.setChavePix(rs.getString("chave_pix"));
            objBeneficiario.setBancoDestino(rs.getString("banco_destino"));
            return objBeneficiario;
        }
    }
}
