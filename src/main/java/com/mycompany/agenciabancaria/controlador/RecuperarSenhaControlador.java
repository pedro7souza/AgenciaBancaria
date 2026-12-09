/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.agenciabancaria.controlador;

import com.mycompany.agenciabancaria.modelo.dao.RecuperarSenhaDao;
import com.mycompany.agenciabancaria.modelo.dao.UsuarioDao;
import com.mycompany.agenciabancaria.modelo.entidade.RecuperarSenha;
import com.mycompany.agenciabancaria.modelo.entidade.Usuario;
import com.mycompany.agenciabancaria.servico.EmailServico;
import com.mycompany.agenciabancaria.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstante.BASE_PATH + "/RecuperarSenhaControlador")
public class RecuperarSenhaControlador extends HttpServlet {

    private UsuarioDao objUsuarioDao = new UsuarioDao();
    private RecuperarSenhaDao objRecuperarDao = new RecuperarSenhaDao();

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
            opcao = "solicitar";
        }

        switch (opcao) {
            case "solicitar":
                solicitarRecuperacao(request, response);
                break;
            case "validarToken":
                validarToken(request, response);
                break;
            case "redefinir":
                redefinirSenha(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                break;
        }
    }

    private void solicitarRecuperacao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        Usuario usuario = objUsuarioDao.buscarPorEmail(email);

        if (usuario == null) {
            request.setAttribute("erro", "Nenhum usuário encontrado com o e-mail informado.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/esqueciSenha.jsp");
            dispatcher.forward(request, response);
            return;
        }

        String token = UUID.randomUUID().toString();
        LocalDateTime expiracao = LocalDateTime.now().plusMinutes(30);

        RecuperarSenha recuperacao = new RecuperarSenha();
        recuperacao.setUsuario(usuario);
        recuperacao.setToken(token);
        recuperacao.setExpiracao(expiracao);
        recuperacao.setUtilizado(false);

        objRecuperarDao.salvar(recuperacao);

        String urlBase = request.getScheme() + "://" + request.getServerName()
                + ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
                + request.getContextPath();

        String linkRecuperacao = urlBase + WebConstante.BASE_PATH
                + "/RecuperarSenhaControlador?opcao=validarToken&token=" + token;

        boolean enviadoPorEmail = EmailServico.enviarEmailRecuperacao(usuario.getEmail(), usuario.getNomeUsuario(), linkRecuperacao);

        if (enviadoPorEmail) {
            request.setAttribute("mensagem", "Um link de recuperação foi enviado para o seu e-mail!");
        } else {
            request.setAttribute("mensagem", "Token gerado com sucesso! Como a rede bloqueou o envio SMTP externo, utilize o link gerado no console do GlassFish ou clique abaixo.");
            request.setAttribute("linkDireto", linkRecuperacao);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/esqueciSenha.jsp");
        dispatcher.forward(request, response);
    }

    private void validarToken(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String token = request.getParameter("token");
        RecuperarSenha recuperacao = objRecuperarDao.buscarPorToken(token);

        if (recuperacao == null || recuperacao.isUtilizado() || recuperacao.getExpiracao().isBefore(LocalDateTime.now())) {
            request.setAttribute("erro", "Link de recuperação inválido, já utilizado ou expirado.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
            return;
        }

        request.setAttribute("token", token);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/redefinirSenha.jsp");
        dispatcher.forward(request, response);
    }

    private void redefinirSenha(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String token = request.getParameter("token");
        String novaSenha = request.getParameter("novaSenha");
        String confirmarSenha = request.getParameter("confirmarSenha");

        RecuperarSenha recuperacao = objRecuperarDao.buscarPorToken(token);

        if (recuperacao == null || recuperacao.isUtilizado() || recuperacao.getExpiracao().isBefore(LocalDateTime.now())) {
            request.setAttribute("erro", "Token inválido ou expirado. Solicite uma nova recuperação.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
            return;
        }

        if (!novaSenha.equals(confirmarSenha)) {
            request.setAttribute("erro", "As senhas informadas não conferem!");
            request.setAttribute("token", token);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/redefinirSenha.jsp");
            dispatcher.forward(request, response);
            return;
        }

        String novoHash = BCrypt.hashpw(novaSenha, BCrypt.gensalt());
        objUsuarioDao.atualizarSenha(recuperacao.getUsuario().getId(), novoHash);
        objRecuperarDao.invalidarToken(token);

        request.setAttribute("mensagem", "Senha redefinida com sucesso! Acesse o sistema com sua nova senha.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }
}