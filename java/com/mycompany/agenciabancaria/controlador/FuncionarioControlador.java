/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.AgenciaDao;
import com.mycompany.agenciabancaria.modelo.dao.FuncionarioDao;
import com.mycompany.agenciabancaria.modelo.entidade.Agencia;
import com.mycompany.agenciabancaria.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    private Funcionario objFuncionario = new Funcionario();
    private FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    private AgenciaDao objAgenciaDao = new AgenciaDao();

    private String idFuncionario = "", idAgencia = "", nome = "", cpf = "", cargo = "", salario = "", dataAdmissao = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idFuncionario = request.getParameter("idFuncionario");
            idAgencia = request.getParameter("idAgencia");
            nome = request.getParameter("nome");
            cpf = request.getParameter("cpf");
            cargo = request.getParameter("cargo");
            salario = request.getParameter("salario");
            dataAdmissao = request.getParameter("dataAdmissao");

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
        objFuncionario.getAgencia().setIdAgencia(Integer.valueOf(idAgencia));
        objFuncionario.setNome(nome);
        objFuncionario.setCpf(cpf);
        objFuncionario.setCargo(cargo);
        objFuncionario.setSalario(Double.valueOf(salario));
        objFuncionario.setDataAdmissao(LocalDate.parse(dataAdmissao));

        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<Agencia> listaAgencia = objAgenciaDao.buscarTodasAgencias();
        request.setAttribute("listaAgencia", listaAgencia);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", idFuncionario);
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("cargo", cargo);
        request.setAttribute("salario", salario);
        request.setAttribute("dataAdmissao", dataAdmissao);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setIdFuncionario(Integer.valueOf(idFuncionario));
        objFuncionario.getAgencia().setIdAgencia(Integer.valueOf(idAgencia));
        objFuncionario.setNome(nome);
        objFuncionario.setCpf(cpf);
        objFuncionario.setCargo(cargo);
        objFuncionario.setSalario(Double.valueOf(salario));
        objFuncionario.setDataAdmissao(LocalDate.parse(dataAdmissao));

        objFuncionarioDao.alterar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", idFuncionario);
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("cargo", cargo);
        request.setAttribute("salario", salario);
        request.setAttribute("dataAdmissao", dataAdmissao);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setIdFuncionario(Integer.valueOf(idFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", 0);
        request.setAttribute("idAgencia", 0);
        request.setAttribute("nome", "");
        request.setAttribute("cpf", "");
        request.setAttribute("cargo", "Gerente Geral");
        request.setAttribute("salario", "");
        request.setAttribute("dataAdmissao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
