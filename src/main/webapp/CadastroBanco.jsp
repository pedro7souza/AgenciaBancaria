<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Bancos</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Bancos</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/BancoControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idBanco" value="${idBanco}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Código do Banco:</label>
                            <input type="text" name="codigo" value="${codigo}" placeholder="Ex: 001" required/>
                        </div>

                        <div class="form-group">
                            <label>Nome da Instituição:</label>
                            <input type="text" name="nome" value="${nome}" placeholder="Ex: Banco do Brasil" required/>
                        </div>

                        <div class="form-group">
                            <label>Código ISPB:</label>
                            <input type="text" name="ispb" value="${ispb}" placeholder="Ex: 00000000"/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/BancoControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaBanco}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>ID</th>
                            <th>CÓDIGO</th>
                            <th>NOME DO BANCO</th>
                            <th>ISPB</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="banco" items="${listaBanco}">
                            <tr>
                                <td>${banco.idBanco}</td>
                                <td>${banco.codigo}</td>
                                <td>${banco.nome}</td>
                                <td>${banco.ispb}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/BancoControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idBanco" value="${banco.idBanco}"/>
                                        <input type="hidden" name="codigo" value="${banco.codigo}"/>
                                        <input type="hidden" name="nome" value="${banco.nome}"/>
                                        <input type="hidden" name="ispb" value="${banco.ispb}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/BancoControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idBanco" value="${banco.idBanco}"/>
                                        <input type="hidden" name="codigo" value="${banco.codigo}"/>
                                        <input type="hidden" name="nome" value="${banco.nome}"/>
                                        <input type="hidden" name="ispb" value="${banco.ispb}"/>
                                        <button type="submit" class="btn-excluir">Excluir</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </div>
            </c:if>
        </div>
    </body>
</html>