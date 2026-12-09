/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.BancoDao;
import com.mycompany.agenciabancaria.modelo.entidade.Banco;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/BancoControlador")
public class BancoControlador extends HttpServlet {

    private Banco objBanco = new Banco();
    private BancoDao objBancoDao = new BancoDao();

    private String idBanco = "", codigo = "", nome = "", ispb = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idBanco = request.getParameter("idBanco");
            codigo = request.getParameter("codigo");
            nome = request.getParameter("nome");
            ispb = request.getParameter("ispb");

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
        objBanco.setCodigo(codigo);
        objBanco.setNome(nome);
        objBanco.setIspb(ispb);

        objBancoDao.salvar(objBanco);
        request.setAttribute("mensagem", "Banco cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Banco> listaBanco = objBancoDao.buscarTodosBancos();
        request.setAttribute("listaBanco", listaBanco);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroBanco.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBanco", idBanco);
        request.setAttribute("codigo", codigo);
        request.setAttribute("nome", nome);
        request.setAttribute("ispb", ispb);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do banco e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objBanco.setIdBanco(Integer.valueOf(idBanco));
        objBanco.setCodigo(codigo);
        objBanco.setNome(nome);
        objBanco.setIspb(ispb);

        objBancoDao.alterar(objBanco);
        request.setAttribute("mensagem", "Banco alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBanco", idBanco);
        request.setAttribute("codigo", codigo);
        request.setAttribute("nome", nome);
        request.setAttribute("ispb", ispb);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para confirmar a exclusão do banco!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objBanco.setIdBanco(Integer.valueOf(idBanco));
        objBancoDao.excluir(objBanco);
        request.setAttribute("mensagem", "Banco excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idBanco", 0);
        request.setAttribute("codigo", "");
        request.setAttribute("nome", "");
        request.setAttribute("ispb", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
