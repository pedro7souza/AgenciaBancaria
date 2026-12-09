/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.ClienteDao;
import com.mycompany.agenciabancaria.modelo.entidade.Cliente;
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

@WebServlet(WebConstante.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    private Cliente objCliente = new Cliente();
    private ClienteDao objClienteDao = new ClienteDao();

    private String idCliente = "", nome = "", cpf = "", email = "", telefone = "", cidade = "", rendaMensal = "", dataCadastro = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idCliente = request.getParameter("idCliente");
            nome = request.getParameter("nome");
            cpf = request.getParameter("cpf");
            email = request.getParameter("email");
            telefone = request.getParameter("telefone");
            cidade = request.getParameter("cidade");
            rendaMensal = request.getParameter("rendaMensal");
            dataCadastro = request.getParameter("dataCadastro");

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
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setEmail(email);
        objCliente.setTelefone(telefone);
        objCliente.setCidade(cidade);
        objCliente.setRendaMensal(Double.valueOf(rendaMensal));
        objCliente.setDataCadastro(LocalDate.parse(dataCadastro));

        objClienteDao.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("cidade", cidade);
        request.setAttribute("rendaMensal", rendaMensal);
        request.setAttribute("dataCadastro", dataCadastro);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setIdCliente(Integer.valueOf(idCliente));
        objCliente.setNome(nome);
        objCliente.setCpf(cpf);
        objCliente.setEmail(email);
        objCliente.setTelefone(telefone);
        objCliente.setCidade(cidade);
        objCliente.setRendaMensal(Double.valueOf(rendaMensal));
        objCliente.setDataCadastro(LocalDate.parse(dataCadastro));

        objClienteDao.alterar(objCliente);
        request.setAttribute("mensagem", "Cliente alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nome", nome);
        request.setAttribute("cpf", cpf);
        request.setAttribute("email", email);
        request.setAttribute("telefone", telefone);
        request.setAttribute("cidade", cidade);
        request.setAttribute("rendaMensal", rendaMensal);
        request.setAttribute("dataCadastro", dataCadastro);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setIdCliente(Integer.valueOf(idCliente));
        objClienteDao.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", 0);
        request.setAttribute("nome", "");
        request.setAttribute("cpf", "");
        request.setAttribute("email", "");
        request.setAttribute("telefone", "");
        request.setAttribute("cidade", "");
        request.setAttribute("rendaMensal", "");
        request.setAttribute("dataCadastro", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
