<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastrar Novo Usuário</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container" style="max-width: 480px; margin-top: 60px;">
            <h1>Cadastro de Usuário</h1>

            <div class="card-form">
                <c:if test="${not empty erro}">
                    <div class="mensagem-alerta" style="background-color: #FEE2E2; border-left-color: #DC2626; color: #991B1B;">
                        ${erro}
                    </div>
                </c:if>

                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                    <input type="hidden" name="opcao" value="cadastrar"/>

                    <div class="form-group" style="margin-bottom: 15px;">
                        <label>Nome de Usuário (Login):</label>
                        <input type="text" name="nomeUsuario" placeholder="Ex: joao.silva" required/>
                    </div>

                    <div class="form-group" style="margin-bottom: 15px;">
                        <label>E-mail (para recuperação de senha):</label>
                        <input type="email" name="email" placeholder="seuemail@dominio.com" required/>
                    </div>

                    <div class="form-group" style="margin-bottom: 20px;">
                        <label>Senha:</label>
                        <input type="password" name="senha" placeholder="Mínimo 6 caracteres" required/>
                    </div>

                    <div class="botoes-acao">
                        <button type="submit" class="btn-salvar">Cadastrar</button>
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn-cancelar" style="padding: 10px 20px; border-radius: 6px; text-decoration: none; font-size: 14px; font-weight: 600;">
                            Voltar ao Login
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </body>
</html>