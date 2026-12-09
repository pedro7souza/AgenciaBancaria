/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.ContaDao;
import com.mycompany.agenciabancaria.modelo.dao.TransacaoDao;
import com.mycompany.agenciabancaria.modelo.entidade.Conta;
import com.mycompany.agenciabancaria.modelo.entidade.Transacao;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/TransacaoControlador")
public class TransacaoControlador extends HttpServlet {

    private Transacao objTransacao = new Transacao();
    private TransacaoDao objTransacaoDao = new TransacaoDao();
    
    private ContaDao objContaDao = new ContaDao(); 

    private String idTransacao = "", idContaOrigem = "", idContaDestino = "", tipo = "", valor = "", descricao = "", dataTransacao = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            idTransacao = request.getParameter("idTransacao");
            idContaOrigem = request.getParameter("idContaOrigem");
            idContaDestino = request.getParameter("idContaDestino");
            tipo = request.getParameter("tipo");
            valor = request.getParameter("valor");
            descricao = request.getParameter("descricao");
            dataTransacao = request.getParameter("dataTransacao");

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
            response.getWriter().println("Erro: um ou mais parâmetros numéricos não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objTransacao.setTipo(tipo);
        objTransacao.setValor(new BigDecimal(valor));
        objTransacao.setDescricao(descricao);
        
        if(dataTransacao != null && !dataTransacao.isEmpty()){
             objTransacao.setDataTransacao(LocalDateTime.parse(dataTransacao));
        } else {
             objTransacao.setDataTransacao(LocalDateTime.now());
        }

        objTransacao.getContaOrigem().setIdConta(Integer.valueOf(idContaOrigem));
        objTransacao.getContaDestino().setIdConta(Integer.valueOf(idContaDestino));

        objTransacaoDao.salvar(objTransacao);
        request.setAttribute("mensagem", "Transação cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Transacao> listaTransacao = objTransacaoDao.buscarTodasTransacoes();
        request.setAttribute("listaTransacao", listaTransacao);

        List<Conta> listaContas = objContaDao.buscarTodasContas(); // Supondo que este método exista
        request.setAttribute("listaContas", listaContas);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroTransacao.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idTransacao", idTransacao);
        request.setAttribute("idContaOrigem", idContaOrigem);
        request.setAttribute("idContaDestino", idContaDestino);
        request.setAttribute("tipo", tipo);
        request.setAttribute("valor", valor);
        request.setAttribute("descricao", descricao);
        request.setAttribute("dataTransacao", dataTransacao);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objTransacao.setIdTransacao(Integer.valueOf(idTransacao));
        objTransacao.setTipo(tipo);
        objTransacao.setValor(new BigDecimal(valor));
        objTransacao.setDescricao(descricao);
        
        if(dataTransacao != null && !dataTransacao.isEmpty()){
             objTransacao.setDataTransacao(LocalDateTime.parse(dataTransacao));
        }
        
        objTransacao.getContaOrigem().setIdConta(Integer.valueOf(idContaOrigem));
        objTransacao.getContaDestino().setIdConta(Integer.valueOf(idContaDestino));

        objTransacaoDao.alterar(objTransacao);
        request.setAttribute("mensagem", "Transação alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idTransacao", idTransacao);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objTransacao.setIdTransacao(Integer.valueOf(idTransacao));
        objTransacaoDao.excluir(objTransacao);
        request.setAttribute("mensagem", "Transação excluída!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idTransacao", 0);
        request.setAttribute("idContaOrigem", 0);
        request.setAttribute("idContaDestino", 0);
        request.setAttribute("tipo", "");
        request.setAttribute("valor", "");
        request.setAttribute("descricao", "");
        request.setAttribute("dataTransacao", "");
        encaminharPagina(request, response);
    }
}
