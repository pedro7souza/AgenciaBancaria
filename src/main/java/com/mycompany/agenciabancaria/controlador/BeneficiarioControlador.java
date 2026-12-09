/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.BeneficiarioDao;
import com.mycompany.agenciabancaria.modelo.dao.ClienteDao;
import com.mycompany.agenciabancaria.modelo.entidade.Beneficiario;
import com.mycompany.agenciabancaria.modelo.entidade.Cliente;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/BeneficiarioControlador")
public class BeneficiarioControlador extends HttpServlet {

    private Beneficiario objBeneficiario = new Beneficiario();
    private BeneficiarioDao objBeneficiarioDao = new BeneficiarioDao();
    private ClienteDao objClienteDao = new ClienteDao();

    private String idBeneficiario = "", idCliente = "", nomeFavorecido = "", cpfCnpj = "", chavePix = "", bancoDestino = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idBeneficiario = request.getParameter("idBeneficiario");
            idCliente = request.getParameter("idCliente");
            nomeFavorecido = request.getParameter("nomeFavorecido");
            cpfCnpj = request.getParameter("cpfCnpj");
            chavePix = request.getParameter("chavePix");
            bancoDestino = request.getParameter("bancoDestino");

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
        objBeneficiario.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objBeneficiario.setNomeFavorecido(nomeFavorecido);
        objBeneficiario.setCpfCnpj(cpfCnpj);
        objBeneficiario.setChavePix(chavePix);
        objBeneficiario.setBancoDestino(bancoDestino);

        objBeneficiarioDao.salvar(objBeneficiario);
        request.setAttribute("mensagem", "Favorecido cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Beneficiario> listaBeneficiario = objBeneficiarioDao.buscarTodosBeneficiarios();
        request.setAttribute("listaBeneficiario", listaBeneficiario);

        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroBeneficiario.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBeneficiario", idBeneficiario);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nomeFavorecido", nomeFavorecido);
        request.setAttribute("cpfCnpj", cpfCnpj);
        request.setAttribute("chavePix", chavePix);
        request.setAttribute("bancoDestino", bancoDestino);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objBeneficiario.setIdBeneficiario(Integer.valueOf(idBeneficiario));
        objBeneficiario.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objBeneficiario.setNomeFavorecido(nomeFavorecido);
        objBeneficiario.setCpfCnpj(cpfCnpj);
        objBeneficiario.setChavePix(chavePix);
        objBeneficiario.setBancoDestino(bancoDestino);

        objBeneficiarioDao.alterar(objBeneficiario);
        request.setAttribute("mensagem", "Favorecido alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBeneficiario", idBeneficiario);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nomeFavorecido", nomeFavorecido);
        request.setAttribute("cpfCnpj", cpfCnpj);
        request.setAttribute("chavePix", chavePix);
        request.setAttribute("bancoDestino", bancoDestino);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objBeneficiario.setIdBeneficiario(Integer.valueOf(idBeneficiario));
        objBeneficiarioDao.excluir(objBeneficiario);
        request.setAttribute("mensagem", "Favorecido excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBeneficiario", 0);
        request.setAttribute("idCliente", 0);
        request.setAttribute("nomeFavorecido", "");
        request.setAttribute("cpfCnpj", "");
        request.setAttribute("chavePix", "");
        request.setAttribute("bancoDestino", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
