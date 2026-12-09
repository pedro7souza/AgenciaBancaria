<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Redefinir Senha</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container" style="max-width: 480px; margin-top: 60px;">
            <h1>Cadastrar Nova Senha</h1>

            <div class="card-form">
                <c:if test="${not empty erro}">
                    <div class="mensagem-alerta" style="background-color: #FEE2E2; border-left-color: #DC2626; color: #991B1B;">
                        ${erro}
                    </div>
                </c:if>

                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                    <input type="hidden" name="opcao" value="redefinir"/>
                    <input type="hidden" name="token" value="${token}"/>

                    <div class="form-group" style="margin-bottom: 15px;">
                        <label>Nova Senha:</label>
                        <input type="password" name="novaSenha" placeholder="Digite a nova senha" required/>
                    </div>

                    <div class="form-group" style="margin-bottom: 20px;">
                        <label>Confirmar Nova Senha:</label>
                        <input type="password" name="confirmarSenha" placeholder="Repita a nova senha" required/>
                    </div>

                    <button type="submit" class="btn-salvar" style="width: 100%; padding: 12px;">Salvar Nova Senha</button>
                </form>
            </div>
        </div>
    </body>
</html>