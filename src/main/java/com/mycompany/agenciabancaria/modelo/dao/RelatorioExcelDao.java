/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.modelo.dao;

import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioExcelDao {

    private CellStyle criarEstiloCabecalho(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle criarEstiloMoeda(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        DataFormat format = wb.createDataFormat();
        style.setDataFormat(format.getFormat("R$ #,##0.00"));
        return style;
    }

    private void ajustarColunas(Sheet sheet, int numColunas) {
        for (int i = 0; i < numColunas; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    // RELATÓRIO 6: Ranking de Clientes por Patrimônio e Renda
    public void gerarRelatorioRankingClientes(OutputStream out) throws Exception {
        String sql = "SELECT c.id_cliente, c.nome, c.cpf, c.cidade, c.renda_mensal, "
                   + "COUNT(ct.id_conta) AS qtdContas, "
                   + "COALESCE(SUM(ct.saldo), 0) AS saldoTotal "
                   + "FROM cliente c "
                   + "LEFT JOIN conta ct ON c.id_cliente = ct.id_cliente "
                   + "GROUP BY c.id_cliente, c.nome, c.cpf, c.cidade, c.renda_mensal "
                   + "ORDER BY saldoTotal DESC, c.renda_mensal DESC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Ranking Clientes");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"ID", "Cliente", "CPF", "Cidade", "Renda Mensal", "Qtd. Contas", "Saldo Consolidado"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("id_cliente"));
                row.createCell(1).setCellValue(rs.getString("nome"));
                row.createCell(2).setCellValue(rs.getString("cpf"));
                row.createCell(3).setCellValue(rs.getString("cidade") != null ? rs.getString("cidade") : "-");

                Cell cRenda = row.createCell(4);
                cRenda.setCellValue(rs.getDouble("renda_mensal"));
                cRenda.setCellStyle(moedaStyle);

                row.createCell(5).setCellValue(rs.getInt("qtdContas"));

                Cell cSaldo = row.createCell(6);
                cSaldo.setCellValue(rs.getDouble("saldoTotal"));
                cSaldo.setCellStyle(moedaStyle);
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 7: Contas em Alerta (Bloqueadas, Encerradas ou com Saldo Negativo)
    public void gerarRelatorioContasAlerta(OutputStream out) throws Exception {
        String sql = "SELECT ct.id_conta, ct.numero, ct.tipo, ct.saldo, ct.limite_cheque, ct.status, "
                   + "c.nome AS nomeCliente, c.telefone, a.numero AS numAgencia, a.nome_agencia "
                   + "FROM conta ct "
                   + "INNER JOIN cliente c ON ct.id_cliente = c.id_cliente "
                   + "INNER JOIN agencia a ON ct.id_agencia = a.id_agencia "
                   + "WHERE ct.saldo < 0 OR ct.status <> 'Ativa' "
                   + "ORDER BY ct.saldo ASC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Contas em Alerta");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"ID Conta", "Número", "Tipo", "Cliente", "Telefone", "Agência", "Saldo Atual", "Limite Cheque", "Status"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("id_conta"));
                row.createCell(1).setCellValue(rs.getString("numero"));
                row.createCell(2).setCellValue(rs.getString("tipo"));
                row.createCell(3).setCellValue(rs.getString("nomeCliente"));
                row.createCell(4).setCellValue(rs.getString("telefone"));
                row.createCell(5).setCellValue(rs.getString("numAgencia") + " - " + rs.getString("nome_agencia"));

                Cell cSaldo = row.createCell(6);
                cSaldo.setCellValue(rs.getDouble("saldo"));
                cSaldo.setCellStyle(moedaStyle);

                Cell cLimite = row.createCell(7);
                cLimite.setCellValue(rs.getDouble("limite_cheque"));
                cLimite.setCellStyle(moedaStyle);

                row.createCell(8).setCellValue(rs.getString("status"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 8: Mapeamento de Favorecidos e Chaves PIX
    public void gerarRelatorioBeneficiarios(OutputStream out) throws Exception {
        String sql = "SELECT b.id_beneficiario, c.nome AS clienteTitular, c.cpf AS cpfTitular, "
                   + "b.nome_favorecido, b.cpf_cnpj, b.chave_pix, b.banco_destino "
                   + "FROM beneficiario b "
                   + "INNER JOIN cliente c ON b.id_cliente = c.id_cliente "
                   + "ORDER BY c.nome, b.nome_favorecido";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Favorecidos PIX");
            CellStyle headerStyle = criarEstiloCabecalho(wb);

            String[] colunas = {"ID", "Cliente Titular", "CPF Titular", "Favorecido", "CPF/CNPJ Favorecido", "Chave PIX", "Banco Destino"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("id_beneficiario"));
                row.createCell(1).setCellValue(rs.getString("clienteTitular"));
                row.createCell(2).setCellValue(rs.getString("cpfTitular"));
                row.createCell(3).setCellValue(rs.getString("nome_favorecido"));
                row.createCell(4).setCellValue(rs.getString("cpf_cnpj"));
                row.createCell(5).setCellValue(rs.getString("chave_pix"));
                row.createCell(6).setCellValue(rs.getString("banco_destino"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 9: Projeção Financeira de Empréstimos
    public void gerarRelatorioProjecaoEmprestimos(OutputStream out) throws Exception {
        String sql = "SELECT e.id_emprestimo, c.nome AS cliente, ct.numero AS conta, "
                   + "e.valor, e.taxa_juros, e.parcelas, "
                   + "DATE_FORMAT(e.data_contratacao, '%d/%m/%Y') AS dataFmt, e.status "
                   + "FROM emprestimo e "
                   + "INNER JOIN cliente c ON e.id_cliente = c.id_cliente "
                   + "INNER JOIN conta ct ON e.id_conta = ct.id_conta "
                   + "ORDER BY e.data_contratacao DESC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Projeção Empréstimos");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"ID", "Cliente", "Conta", "Data", "Capital (R$)", "Taxa (%)", "Parcelas", "Total Estimado", "Valor Parcela", "Status"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                double valor = rs.getDouble("valor");
                double taxa = rs.getDouble("taxa_juros");
                int parcelas = rs.getInt("parcelas");
                double montanteTotal = valor * Math.pow(1 + (taxa / 100.0), parcelas);
                double valorParcela = parcelas > 0 ? montanteTotal / parcelas : montanteTotal;

                row.createCell(0).setCellValue(rs.getInt("id_emprestimo"));
                row.createCell(1).setCellValue(rs.getString("cliente"));
                row.createCell(2).setCellValue(rs.getString("conta"));
                row.createCell(3).setCellValue(rs.getString("dataFmt"));

                Cell cVal = row.createCell(4);
                cVal.setCellValue(valor);
                cVal.setCellStyle(moedaStyle);

                row.createCell(5).setCellValue(taxa + "%");
                row.createCell(6).setCellValue(parcelas);

                Cell cTot = row.createCell(7);
                cTot.setCellValue(montanteTotal);
                cTot.setCellStyle(moedaStyle);

                Cell cParc = row.createCell(8);
                cParc.setCellValue(valorParcela);
                cParc.setCellStyle(moedaStyle);

                row.createCell(9).setCellValue(rs.getString("status"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 10: Auditoria de Usuários e Tokens de Recuperação
    public void gerarRelatorioAuditoriaUsuarios(OutputStream out) throws Exception {
        String sql = "SELECT u.id, u.nomeusuario, u.email, "
                   + "COUNT(r.id) AS totalSolicitacoes, "
                   + "COALESCE(DATE_FORMAT(MAX(r.expiracao), '%d/%m/%Y %H:%i'), 'Nenhuma') AS ultimaSolicitacao "
                   + "FROM usuario u "
                   + "LEFT JOIN recuperar_senha r ON u.id = r.id_usuario "
                   + "GROUP BY u.id, u.nomeusuario, u.email "
                   + "ORDER BY u.id ASC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Auditoria Usuários");
            CellStyle headerStyle = criarEstiloCabecalho(wb);

            String[] colunas = {"ID Usuário", "Login", "E-mail Cadastrado", "Solicitações Reset Senha", "Última Expiração Token"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("id"));
                row.createCell(1).setCellValue(rs.getString("nomeusuario"));
                row.createCell(2).setCellValue(rs.getString("email"));
                row.createCell(3).setCellValue(rs.getInt("totalSolicitacoes"));
                row.createCell(4).setCellValue(rs.getString("ultimaSolicitacao"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }
}
