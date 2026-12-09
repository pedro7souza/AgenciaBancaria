/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.CartaoDao;
import com.mycompany.agenciabancaria.modelo.dao.ContaDao;
import com.mycompany.agenciabancaria.modelo.entidade.Cartao;
import com.mycompany.agenciabancaria.modelo.entidade.Conta;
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

@WebServlet(WebConstante.BASE_PATH + "/CartaoControlador")
public class CartaoControlador extends HttpServlet {

    private Cartao objCartao = new Cartao();
    private CartaoDao objCartaoDao = new CartaoDao();
    private ContaDao objContaDao = new ContaDao();

    private String idCartao = "", idConta = "", numero = "", tipo = "", bandeira = "", limiteCredito = "", validade = "", status = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idCartao = request.getParameter("idCartao");
            idConta = request.getParameter("idConta");
            numero = request.getParameter("numero");
            tipo = request.getParameter("tipo");
            bandeira = request.getParameter("bandeira");
            limiteCredito = request.getParameter("limiteCredito");
            validade = request.getParameter("validade");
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
        objCartao.getConta().setIdConta(Integer.valueOf(idConta));
        objCartao.setNumero(numero);
        objCartao.setTipo(tipo);
        objCartao.setBandeira(bandeira);
        objCartao.setLimiteCredito(Double.valueOf(limiteCredito));
        objCartao.setValidade(LocalDate.parse(validade));
        objCartao.setStatus(status);

        objCartaoDao.salvar(objCartao);
        request.setAttribute("mensagem", "Cartão cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cartao> listaCartao = objCartaoDao.buscarTodosCartoes();
        request.setAttribute("listaCartao", listaCartao);

        List<Conta> listaConta = objContaDao.buscarTodasContas();
        request.setAttribute("listaConta", listaConta);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCartao.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCartao", idCartao);
        request.setAttribute("idConta", idConta);
        request.setAttribute("numero", numero);
        request.setAttribute("tipo", tipo);
        request.setAttribute("bandeira", bandeira);
        request.setAttribute("limiteCredito", limiteCredito);
        request.setAttribute("validade", validade);
        request.setAttribute("status", status);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCartao.setIdCartao(Integer.valueOf(idCartao));
        objCartao.getConta().setIdConta(Integer.valueOf(idConta));
        objCartao.setNumero(numero);
        objCartao.setTipo(tipo);
        objCartao.setBandeira(bandeira);
        objCartao.setLimiteCredito(Double.valueOf(limiteCredito));
        objCartao.setValidade(LocalDate.parse(validade));
        objCartao.setStatus(status);

        objCartaoDao.alterar(objCartao);
        request.setAttribute("mensagem", "Cartão alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCartao", idCartao);
        request.setAttribute("idConta", idConta);
        request.setAttribute("numero", numero);
        request.setAttribute("tipo", tipo);
        request.setAttribute("bandeira", bandeira);
        request.setAttribute("limiteCredito", limiteCredito);
        request.setAttribute("validade", validade);
        request.setAttribute("status", status);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCartao.setIdCartao(Integer.valueOf(idCartao));
        objCartaoDao.excluir(objCartao);
        request.setAttribute("mensagem", "Cartão excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCartao", 0);
        request.setAttribute("idConta", 0);
        request.setAttribute("numero", "");
        request.setAttribute("tipo", "Multiplo");
        request.setAttribute("bandeira", "Visa");
        request.setAttribute("limiteCredito", "0.00");
        request.setAttribute("validade", "");
        request.setAttribute("status", "Ativo");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
