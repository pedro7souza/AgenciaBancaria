<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Acesso ao Sistema Bancário</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container" style="max-width: 460px; margin-top: 70px;">
            <div class="hero-banner" style="padding: 25px; text-align: center; margin-bottom: 20px;">
                <h2 style="font-size: 22px;">Sistema de Gestão Bancária</h2>
                <p style="font-size: 13px;">Identifique-se para acessar o painel administrativo</p>
            </div>

            <div class="card-form">
                <c:if test="${not empty mensagem}">
                    <div class="mensagem-alerta">${mensagem}</div>
                </c:if>
                <c:if test="${not empty erro}">
                    <div class="mensagem-alerta" style="background-color: #FEE2E2; border-left-color: #DC2626; color: #991B1B;">
                        ${erro}
                    </div>
                </c:if>

                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                    <input type="hidden" name="opcao" value="login"/>

                    <div class="form-group" style="margin-bottom: 15px;">
                        <label>Nome de Usuário:</label>
                        <input type="text" name="nomeUsuario" placeholder="Digite seu usuário" required/>
                    </div>

                    <div class="form-group" style="margin-bottom: 20px;">
                        <label>Senha:</label>
                        <input type="password" name="senha" placeholder="Digite sua senha" required/>
                    </div>

                    <button type="submit" class="btn-salvar" style="width: 100%; padding: 12px;">Entrar no Sistema</button>
                </form>

                <div style="margin-top: 18px; display: flex; justify-content: space-between; font-size: 13px;">
                    <a href="${pageContext.request.contextPath}/CadastrarUsuario.jsp" style="color: #1E40AF; font-weight: 600; text-decoration: none;">
                        Criar nova conta
                    </a>
                    <a href="${pageContext.request.contextPath}/esqueciSenha.jsp" style="color: #0F2C59; font-weight: 600; text-decoration: none;">
                        Esqueci minha senha
                    </a>
                </div>
            </div>
        </div>
    </body>
</html>