/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.ClienteDao;
import com.mycompany.agenciabancaria.modelo.dao.ContaDao;
import com.mycompany.agenciabancaria.modelo.dao.EmprestimoDao;
import com.mycompany.agenciabancaria.modelo.entidade.Cliente;
import com.mycompany.agenciabancaria.modelo.entidade.Conta;
import com.mycompany.agenciabancaria.modelo.entidade.Emprestimo;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/EmprestimoControlador")
public class EmprestimoControlador extends HttpServlet {

    private Emprestimo objEmprestimo = new Emprestimo();
    private EmprestimoDao objEmprestimoDao = new EmprestimoDao();
    private ClienteDao objClienteDao = new ClienteDao();
    private ContaDao objContaDao = new ContaDao();

    private String idEmprestimo = "", idCliente = "", idConta = "", valor = "", taxaJuros = "", parcelas = "", dataContratacao = "", status = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idEmprestimo = request.getParameter("idEmprestimo");
            idCliente = request.getParameter("idCliente");
            idConta = request.getParameter("idConta");
            valor = request.getParameter("valor");
            taxaJuros = request.getParameter("taxaJuros");
            parcelas = request.getParameter("parcelas");
            dataContratacao = request.getParameter("dataContratacao");
            status = request.getParameter("status");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEmprestimo.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objEmprestimo.getConta().setIdConta(Integer.valueOf(idConta));
        objEmprestimo.setValor(Double.valueOf(valor));
        objEmprestimo.setTaxaJuros(Double.valueOf(taxaJuros));
        objEmprestimo.setParcelas(Integer.valueOf(parcelas));
        objEmprestimo.setDataContratacao(LocalDate.parse(dataContratacao));
        objEmprestimo.setStatus(status);

        objEmprestimoDao.salvar(objEmprestimo);
        request.setAttribute("mensagem", "Empréstimo cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Emprestimo> listaEmprestimo = objEmprestimoDao.buscarTodosEmprestimos();
        request.setAttribute("listaEmprestimo", listaEmprestimo);

        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        List<Conta> listaConta = objContaDao.buscarTodasContas();
        request.setAttribute("listaConta", listaConta);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroEmprestimo.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idEmprestimo", idEmprestimo);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("idConta", idConta);
        request.setAttribute("valor", valor);
        request.setAttribute("taxaJuros", taxaJuros);
        request.setAttribute("parcelas", parcelas);
        request.setAttribute("dataContratacao", dataContratacao);
        request.setAttribute("status", status);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEmprestimo.setIdEmprestimo(Integer.valueOf(idEmprestimo));
        objEmprestimo.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objEmprestimo.getConta().setIdConta(Integer.valueOf(idConta));
        objEmprestimo.setValor(Double.valueOf(valor));
        objEmprestimo.setTaxaJuros(Double.valueOf(taxaJuros));
        objEmprestimo.setParcelas(Integer.valueOf(parcelas));
        objEmprestimo.setDataContratacao(LocalDate.parse(dataContratacao));
        objEmprestimo.setStatus(status);

        objEmprestimoDao.alterar(objEmprestimo);
        request.setAttribute("mensagem", "Empréstimo alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idEmprestimo", idEmprestimo);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("idConta", idConta);
        request.setAttribute("valor", valor);
        request.setAttribute("taxaJuros", taxaJuros);
        request.setAttribute("parcelas", parcelas);
        request.setAttribute("dataContratacao", dataContratacao);
        request.setAttribute("status", status);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objEmprestimo.setIdEmprestimo(Integer.valueOf(idEmprestimo));
        objEmprestimoDao.excluir(objEmprestimo);
        request.setAttribute("mensagem", "Empréstimo excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idEmprestimo", 0);
        request.setAttribute("idCliente", 0);
        request.setAttribute("idConta", 0);
        request.setAttribute("valor", "");
        request.setAttribute("taxaJuros", "1.99");
        request.setAttribute("parcelas", "12");
        request.setAttribute("dataContratacao", "");
        request.setAttribute("status", "Ativo");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
