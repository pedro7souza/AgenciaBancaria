/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.UsuarioDao;
import com.mycompany.agenciabancaria.modelo.entidade.Usuario;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstante.BASE_PATH + "/LoginControlador")
public class LoginControlador extends HttpServlet {

    private UsuarioDao objUsuarioDao = new UsuarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    protected void processarRequisicao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcao = request.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "logout";
        }

        switch (opcao) {
            case "login":
                autenticar(request, response);
                break;
            case "cadastrar":
                cadastrarUsuario(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            default:
                logout(request, response);
                break;
        }
    }

    private void autenticar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nomeUsuario = request.getParameter("nomeUsuario");
        String senha = request.getParameter("senha");

        Usuario usuario = objUsuarioDao.buscarPorNomeUsuario(nomeUsuario);

        if (usuario != null && BCrypt.checkpw(senha, usuario.getSenhaHash())) {
            HttpSession session = request.getSession(true);
            session.setAttribute("usuarioLogado", usuario);
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } else {
            request.setAttribute("erro", "Usuário ou senha inválidos!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
        }
    }

    private void cadastrarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nomeUsuario = request.getParameter("nomeUsuario");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (objUsuarioDao.buscarPorNomeUsuario(nomeUsuario) != null) {
            request.setAttribute("erro", "Este nome de usuário já está em uso!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastrarUsuario.jsp");
            dispatcher.forward(request, response);
            return;
        }

        if (objUsuarioDao.buscarPorEmail(email) != null) {
            request.setAttribute("erro", "Este e-mail já está cadastrado!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastrarUsuario.jsp");
            dispatcher.forward(request, response);
            return;
        }

        String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNomeUsuario(nomeUsuario);
        novoUsuario.setEmail(email);
        novoUsuario.setSenhaHash(senhaHash);

        objUsuarioDao.salvar(novoUsuario);

        request.setAttribute("mensagem", "Usuário cadastrado com sucesso! Faça seu login abaixo.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}