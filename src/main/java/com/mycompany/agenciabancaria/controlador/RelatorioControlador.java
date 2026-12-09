/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.ConnectionFactory;
import com.mycompany.agenciabancaria.modelo.dao.RelatorioExcelDao;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@WebServlet(name = "RelatorioControlador", urlPatterns = {"/RelatorioControlador", WebConstante.BASE_PATH + "/RelatorioControlador"})
public class RelatorioControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");
        if (tipo == null) {
            response.sendRedirect(request.getContextPath() + "/Relatorios.jsp");
            return;
        }

        try {
            // ================= RELATÓRIOS EXCEL (APACHE POI - ABORDAGEM 3) =================
            if (tipo.startsWith("excel_")) {
                RelatorioExcelDao excelDAO = new RelatorioExcelDao();
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

                switch (tipo) {
                    case "excel_clientes":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Ranking_Clientes.xlsx");
                        excelDAO.gerarRelatorioRankingClientes(response.getOutputStream());
                        break;
                    case "excel_contas_alerta":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Contas_Alerta.xlsx");
                        excelDAO.gerarRelatorioContasAlerta(response.getOutputStream());
                        break;
                    case "excel_beneficiarios":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Favorecidos_PIX.xlsx");
                        excelDAO.gerarRelatorioBeneficiarios(response.getOutputStream());
                        break;
                    case "excel_emprestimos":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Projecao_Emprestimos.xlsx");
                        excelDAO.gerarRelatorioProjecaoEmprestimos(response.getOutputStream());
                        break;
                    case "excel_usuarios":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Auditoria_Usuarios.xlsx");
                        excelDAO.gerarRelatorioAuditoriaUsuarios(response.getOutputStream());
                        break;
                }
                response.getOutputStream().flush();
            }

            // ================= RELATÓRIOS PDF (JASPERREPORTS - ABORDAGEM 1) =================
            else if (tipo.startsWith("pdf_")) {
                String arquivoJrxml = "";
                String nomeDownload = "";

                switch (tipo) {
                    case "pdf_agencias":
                        arquivoJrxml = "/relatorios/rel_agencias_saldos.xml";
                        nomeDownload = "Relatorio_Consolidado_Agencias.pdf";
                        break;
                    case "pdf_emprestimos":
                        arquivoJrxml = "/relatorios/rel_emprestimos.xml";
                        nomeDownload = "Relatorio_Carteira_Emprestimos.pdf";
                        break;
                    case "pdf_transacoes":
                        arquivoJrxml = "/relatorios/rel_transacoes.xml";
                        nomeDownload = "Relatorio_Extrato_Transacoes.pdf";
                        break;
                    case "pdf_cartoes":
                        arquivoJrxml = "/relatorios/rel_cartoes.xml";
                        nomeDownload = "Relatorio_Cartoes_Emitidos.pdf";
                        break;
                    case "pdf_funcionarios":
                        arquivoJrxml = "/relatorios/rel_funcionarios.xml";
                        nomeDownload = "Relatorio_Quadro_Funcionarios.pdf";
                        break;
                }

                try (Connection con = ConnectionFactory.getInstance().getConnection();
                     InputStream jrxmlStream = getServletContext().getResourceAsStream(arquivoJrxml)) {

                    if (jrxmlStream == null) {
                        throw new ServletException("Arquivo " + arquivoJrxml + " não encontrado na pasta Web Pages/relatorios!");
                    }

                    JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);
                    JasperPrint print = JasperFillManager.fillReport(jasperReport, new HashMap<>(), con);

                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition", "inline; filename=" + nomeDownload);
                    JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
                    response.getOutputStream().flush();
                }
            }

        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
    }
}
