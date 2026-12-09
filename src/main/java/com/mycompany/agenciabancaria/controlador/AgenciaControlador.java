/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.AgenciaDao;
import com.mycompany.agenciabancaria.modelo.dao.BancoDao;
import com.mycompany.agenciabancaria.modelo.entidade.Agencia;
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

@WebServlet(WebConstante.BASE_PATH + "/AgenciaControlador")
public class AgenciaControlador extends HttpServlet {
    private Agencia objAgencia = new Agencia();
    private AgenciaDao objAgenciaDao = new AgenciaDao();
    private BancoDao objBancoDao = new BancoDao();

    private String idAgencia = "", idBanco = "", numero = "", nomeAgencia = "", cidade = "", uf = "", telefone = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idAgencia = request.getParameter("idAgencia");
            idBanco = request.getParameter("idBanco");
            numero = request.getParameter("numero");
            nomeAgencia = request.getParameter("nomeAgencia");
            cidade = request.getParameter("cidade");
            uf = request.getParameter("uf");
            telefone = request.getParameter("telefone");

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
        objAgencia.getBanco().setIdBanco(Integer.valueOf(idBanco));
        objAgencia.setNumero(numero);
        objAgencia.setNomeAgencia(nomeAgencia);
        objAgencia.setCidade(cidade);
        objAgencia.setUf(uf.toUpperCase());
        objAgencia.setTelefone(telefone);

        objAgenciaDao.salvar(objAgencia);
        request.setAttribute("mensagem", "Agência cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Agencia> listaAgencia = objAgenciaDao.buscarTodasAgencias();
        request.setAttribute("listaAgencia", listaAgencia);

        List<Banco> listaBanco = objBancoDao.buscarTodosBancos();
        request.setAttribute("listaBanco", listaBanco);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroAgencia.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("idBanco", idBanco);
        request.setAttribute("numero", numero);
        request.setAttribute("nomeAgencia", nomeAgencia);
        request.setAttribute("cidade", cidade);
        request.setAttribute("uf", uf);
        request.setAttribute("telefone", telefone);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados da agência e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objAgencia.setIdAgencia(Integer.valueOf(idAgencia));
        objAgencia.getBanco().setIdBanco(Integer.valueOf(idBanco));
        objAgencia.setNumero(numero);
        objAgencia.setNomeAgencia(nomeAgencia);
        objAgencia.setCidade(cidade);
        objAgencia.setUf(uf.toUpperCase());
        objAgencia.setTelefone(telefone);

        objAgenciaDao.alterar(objAgencia);
        request.setAttribute("mensagem", "Agência alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("idBanco", idBanco);
        request.setAttribute("numero", numero);
        request.setAttribute("nomeAgencia", nomeAgencia);
        request.setAttribute("cidade", cidade);
        request.setAttribute("uf", uf);
        request.setAttribute("telefone", telefone);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para confirmar a exclusão da agência!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objAgencia.setIdAgencia(Integer.valueOf(idAgencia));
        objAgenciaDao.excluir(objAgencia);
        request.setAttribute("mensagem", "Agência excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idAgencia", 0);
        request.setAttribute("idBanco", 0);
        request.setAttribute("numero", "");
        request.setAttribute("nomeAgencia", "");
        request.setAttribute("cidade", "");
        request.setAttribute("uf", "");
        request.setAttribute("telefone", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
