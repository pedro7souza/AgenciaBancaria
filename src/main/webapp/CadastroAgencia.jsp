<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Agências</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Agências</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idAgencia" value="${idAgencia}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Banco:</label>
                            <select name="idBanco" required>
                                <c:forEach var="banco" items="${listaBanco}">
                                    <c:choose>
                                        <c:when test="${banco.idBanco eq idBanco}">
                                            <option selected value="${banco.idBanco}">${banco.codigo} - ${banco.nome}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${banco.idBanco}">${banco.codigo} - ${banco.nome}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Número da Agência:</label>
                            <input type="text" name="numero" value="${numero}" placeholder="Ex: 0001" required/>
                        </div>

                        <div class="form-group">
                            <label>Nome da Agência:</label>
                            <input type="text" name="nomeAgencia" value="${nomeAgencia}" placeholder="Ex: Agência Central" required/>
                        </div>

                        <div class="form-group">
                            <label>Cidade:</label>
                            <input type="text" name="cidade" value="${cidade}" required/>
                        </div>

                        <div class="form-group">
                            <label>UF:</label>
                            <input type="text" name="uf" value="${uf}" maxlength="2" placeholder="MG" required/>
                        </div>

                        <div class="form-group">
                            <label>Telefone:</label>
                            <input type="text" name="telefone" value="${telefone}" placeholder="(35) 3295-0000"/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form id="cadastroForm" name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaAgencia}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>BANCO</th>
                            <th>NÚMERO</th>
                            <th>NOME DA AGÊNCIA</th>
                            <th>CIDADE / UF</th>
                            <th>TELEFONE</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="agencia" items="${listaAgencia}">
                            <tr>
                                <td>${agencia.idAgencia}</td>
                                <td>${agencia.banco.codigo} - ${agencia.banco.nome}</td>
                                <td>${agencia.numero}</td>
                                <td>${agencia.nomeAgencia}</td>
                                <td>${agencia.cidade} - ${agencia.uf}</td>
                                <td>${agencia.telefone}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idAgencia" value="${agencia.idAgencia}"/>
                                        <input type="hidden" name="idBanco" value="${agencia.banco.idBanco}"/>
                                        <input type="hidden" name="numero" value="${agencia.numero}"/>
                                        <input type="hidden" name="nomeAgencia" value="${agencia.nomeAgencia}"/>
                                        <input type="hidden" name="cidade" value="${agencia.cidade}"/>
                                        <input type="hidden" name="uf" value="${agencia.uf}"/>
                                        <input type="hidden" name="telefone" value="${agencia.telefone}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idAgencia" value="${agencia.idAgencia}"/>
                                        <input type="hidden" name="idBanco" value="${agencia.banco.idBanco}"/>
                                        <input type="hidden" name="numero" value="${agencia.numero}"/>
                                        <input type="hidden" name="nomeAgencia" value="${agencia.nomeAgencia}"/>
                                        <input type="hidden" name="cidade" value="${agencia.cidade}"/>
                                        <input type="hidden" name="uf" value="${agencia.uf}"/>
                                        <input type="hidden" name="telefone" value="${agencia.telefone}"/>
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