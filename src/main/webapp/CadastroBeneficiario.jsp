<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Favorecidos</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Favorecidos (Beneficiários)</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idBeneficiario" value="${idBeneficiario}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Cliente Titular:</label>
                            <select name="idCliente" required>
                                <c:forEach var="cliente" items="${listaCliente}">
                                    <c:choose>
                                        <c:when test="${cliente.idCliente eq idCliente}">
                                            <option selected value="${cliente.idCliente}">${cliente.nome} (${cliente.cpf})</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${cliente.idCliente}">${cliente.nome} (${cliente.cpf})</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Nome do Favorecido:</label>
                            <input type="text" name="nomeFavorecido" value="${nomeFavorecido}" required/>
                        </div>

                        <div class="form-group">
                            <label>CPF ou CNPJ:</label>
                            <input type="text" name="cpfCnpj" value="${cpfCnpj}" required/>
                        </div>

                        <div class="form-group">
                            <label>Chave PIX:</label>
                            <input type="text" name="chavePix" value="${chavePix}" required/>
                        </div>

                        <div class="form-group">
                            <label>Banco de Destino:</label>
                            <input type="text" name="bancoDestino" value="${bancoDestino}" placeholder="Ex: Banco do Brasil" required/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaBeneficiario}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>CLIENTE TITULAR</th>
                            <th>FAVORECIDO</th>
                            <th>CPF / CNPJ</th>
                            <th>CHAVE PIX</th>
                            <th>BANCO DESTINO</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="beneficiario" items="${listaBeneficiario}">
                            <tr>
                                <td>${beneficiario.idBeneficiario}</td>
                                <td>${beneficiario.cliente.nome}</td>
                                <td>${beneficiario.nomeFavorecido}</td>
                                <td>${beneficiario.cpfCnpj}</td>
                                <td>${beneficiario.chavePix}</td>
                                <td>${beneficiario.bancoDestino}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idBeneficiario" value="${beneficiario.idBeneficiario}"/>
                                        <input type="hidden" name="idCliente" value="${beneficiario.cliente.idCliente}"/>
                                        <input type="hidden" name="nomeFavorecido" value="${beneficiario.nomeFavorecido}"/>
                                        <input type="hidden" name="cpfCnpj" value="${beneficiario.cpfCnpj}"/>
                                        <input type="hidden" name="chavePix" value="${beneficiario.chavePix}"/>
                                        <input type="hidden" name="bancoDestino" value="${beneficiario.bancoDestino}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idBeneficiario" value="${beneficiario.idBeneficiario}"/>
                                        <input type="hidden" name="idCliente" value="${beneficiario.cliente.idCliente}"/>
                                        <input type="hidden" name="nomeFavorecido" value="${beneficiario.nomeFavorecido}"/>
                                        <input type="hidden" name="cpfCnpj" value="${beneficiario.cpfCnpj}"/>
                                        <input type="hidden" name="chavePix" value="${beneficiario.chavePix}"/>
                                        <input type="hidden" name="bancoDestino" value="${beneficiario.bancoDestino}"/>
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