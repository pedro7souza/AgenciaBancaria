package com.mycompany.agenciabancaria.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();

        // Libera recursos estáticos (CSS, imagens, JS)
        boolean recursoEstatico = uri.startsWith(contextPath + "/css/")
                || uri.endsWith(".css")
                || uri.endsWith(".js")
                || uri.endsWith(".png")
                || uri.endsWith(".jpg");

        // Libera páginas e controladores públicos de autenticação e recuperação de senha
        boolean paginaPublica = uri.endsWith("login.jsp")
                || uri.endsWith("logOut.jsp")
                || uri.endsWith("CadastrarUsuario.jsp")
                || uri.endsWith("esqueciSenha.jsp")
                || uri.endsWith("redefinirSenha.jsp")
                || uri.contains("LoginControlador")
                || uri.contains("RecuperarSenhaControlador");

        HttpSession session = req.getSession(false);
        boolean usuarioLogado = (session != null && session.getAttribute("usuarioLogado") != null);

        if (usuarioLogado || paginaPublica || recursoEstatico) {
            chain.doFilter(request, response);
        } else {
            res.sendRedirect(contextPath + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
    }
}