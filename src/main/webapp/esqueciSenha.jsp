<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Recuperar Senha</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container" style="max-width: 480px; margin-top: 60px;">
            <h1>Esqueci Minha Senha</h1>

            <div class="card-form">
                <p style="font-size: 14px; color: #64748B; margin-bottom: 18px;">
                    Informe o e-mail cadastrado na sua conta. Enviaremos um link temporário para você redefinir sua senha.
                </p>

                <c:if test="${not empty mensagem}">
                    <div class="mensagem-alerta">
                        ${mensagem}
                        <c:if test="${not empty linkDireto}">
                            <div style="margin-top: 10px;">
                                <a href="${linkDireto}" style="color: #0F2C59; font-weight: 700; text-decoration: underline;">
                                    Acessar link de redefinição agora
                                </a>
                            </div>
                        </c:if>
                    </div>
                </c:if>
                <c:if test="${not empty erro}">
                    <div class="mensagem-alerta" style="background-color: #FEE2E2; border-left-color: #DC2626; color: #991B1B;">
                        ${erro}
                    </div>
                </c:if>

                <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                    <input type="hidden" name="opcao" value="solicitar"/>

                    <div class="form-group" style="margin-bottom: 20px;">
                        <label>E-mail Cadastrado:</label>
                        <input type="email" name="email" placeholder="seuemail@dominio.com" required/>
                    </div>

                    <div class="botoes-acao">
                        <button type="submit" class="btn-salvar">Enviar Link de Recuperação</button>
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn-cancelar" style="padding: 10px 20px; border-radius: 6px; text-decoration: none; font-size: 14px; font-weight: 600;">
                            Cancelar
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </body>
</html>