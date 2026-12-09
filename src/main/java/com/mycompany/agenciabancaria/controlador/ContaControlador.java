/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.AgenciaDao;
import com.mycompany.agenciabancaria.modelo.dao.ClienteDao;
import com.mycompany.agenciabancaria.modelo.dao.ContaDao;
import com.mycompany.agenciabancaria.modelo.entidade.Agencia;
import com.mycompany.agenciabancaria.modelo.entidade.Cliente;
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

@WebServlet(WebConstante.BASE_PATH + "/ContaControlador")
public class ContaControlador extends HttpServlet {

    private Conta objConta = new Conta();
    private ContaDao objContaDao = new ContaDao();
    private ClienteDao objClienteDao = new ClienteDao();
    private AgenciaDao objAgenciaDao = new AgenciaDao();

    private String idConta = "", idCliente = "", idAgencia = "", numero = "", tipo = "", saldo = "", limiteCheque = "", status = "", dataAbertura = "", opcao = "";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            idConta = request.getParameter("idConta");
            idCliente = request.getParameter("idCliente");
            idAgencia = request.getParameter("idAgencia");
            numero = request.getParameter("numero");
            tipo = request.getParameter("tipo");
            saldo = request.getParameter("saldo");
            limiteCheque = request.getParameter("limiteCheque");
            status = request.getParameter("status");
            dataAbertura = request.getParameter("dataAbertura");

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
        objConta.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objConta.getAgencia().setIdAgencia(Integer.valueOf(idAgencia));
        objConta.setNumero(numero);
        objConta.setTipo(tipo);
        objConta.setSaldo(Double.valueOf(saldo));
        objConta.setLimiteCheque(Double.valueOf(limiteCheque));
        objConta.setStatus(status);
        objConta.setDataAbertura(LocalDate.parse(dataAbertura));

        objContaDao.salvar(objConta);
        request.setAttribute("mensagem", "Conta cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Conta> listaConta = objContaDao.buscarTodasContas();
        request.setAttribute("listaConta", listaConta);

        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        List<Agencia> listaAgencia = objAgenciaDao.buscarTodasAgencias();
        request.setAttribute("listaAgencia", listaAgencia);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroConta.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idConta", idConta);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("numero", numero);
        request.setAttribute("tipo", tipo);
        request.setAttribute("saldo", saldo);
        request.setAttribute("limiteCheque", limiteCheque);
        request.setAttribute("status", status);
        request.setAttribute("dataAbertura", dataAbertura);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objConta.setIdConta(Integer.valueOf(idConta));
        objConta.getCliente().setIdCliente(Integer.valueOf(idCliente));
        objConta.getAgencia().setIdAgencia(Integer.valueOf(idAgencia));
        objConta.setNumero(numero);
        objConta.setTipo(tipo);
        objConta.setSaldo(Double.valueOf(saldo));
        objConta.setLimiteCheque(Double.valueOf(limiteCheque));
        objConta.setStatus(status);
        objConta.setDataAbertura(LocalDate.parse(dataAbertura));

        objContaDao.alterar(objConta);
        request.setAttribute("mensagem", "Conta alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idConta", idConta);
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("idAgencia", idAgencia);
        request.setAttribute("numero", numero);
        request.setAttribute("tipo", tipo);
        request.setAttribute("saldo", saldo);
        request.setAttribute("limiteCheque", limiteCheque);
        request.setAttribute("status", status);
        request.setAttribute("dataAbertura", dataAbertura);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objConta.setIdConta(Integer.valueOf(idConta));
        objContaDao.excluir(objConta);
        request.setAttribute("mensagem", "Conta excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idConta", 0);
        request.setAttribute("idCliente", 0);
        request.setAttribute("idAgencia", 0);
        request.setAttribute("numero", "");
        request.setAttribute("tipo", "Corrente");
        request.setAttribute("saldo", "0.00");
        request.setAttribute("limiteCheque", "0.00");
        request.setAttribute("status", "Ativa");
        request.setAttribute("dataAbertura", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
