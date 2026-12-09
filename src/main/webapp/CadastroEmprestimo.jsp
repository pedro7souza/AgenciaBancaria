<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Empréstimos</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Empréstimos</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idEmprestimo" value="${idEmprestimo}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Cliente Solicitante:</label>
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
                            <label>Conta para Crédito:</label>
                            <select name="idConta" required>
                                <c:forEach var="conta" items="${listaConta}">
                                    <c:choose>
                                        <c:when test="${conta.idConta eq idConta}">
                                            <option selected value="${conta.idConta}">Conta ${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${conta.idConta}">Conta ${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Valor do Empréstimo (R$):</label>
                            <input type="number" step="0.01" name="valor" value="${valor}" required/>
                        </div>

                        <div class="form-group">
                            <label>Taxa de Juros (% a.m.):</label>
                            <input type="number" step="0.01" name="taxaJuros" value="${taxaJuros}" required/>
                        </div>

                        <div class="form-group">
                            <label>Número de Parcelas:</label>
                            <input type="number" name="parcelas" value="${parcelas}" required/>
                        </div>

                        <div class="form-group">
                            <label>Data de Contratação:</label>
                            <input type="date" name="dataContratacao" value="${dataContratacao}" required/>
                        </div>

                        <div class="form-group">
                            <label>Status do Contrato:</label>
                            <select name="status" required>
                                <option value="Ativo" ${status eq 'Ativo' ? 'selected' : ''}>Ativo</option>
                                <option value="Pago" ${status eq 'Pago' ? 'selected' : ''}>Pago</option>
                                <option value="Inadimplente" ${status eq 'Inadimplente' ? 'selected' : ''}>Inadimplente</option>
                            </select>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaEmprestimo}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>CLIENTE</th>
                            <th>CONTA</th>
                            <th>VALOR</th>
                            <th>JUROS</th>
                            <th>PARCELAS</th>
                            <th>DATA</th>
                            <th>STATUS</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="emprestimo" items="${listaEmprestimo}">
                            <tr>
                                <td>${emprestimo.idEmprestimo}</td>
                                <td>${emprestimo.cliente.nome}</td>
                                <td>${emprestimo.conta.numero}</td>
                                <td>R$ ${emprestimo.valor}</td>
                                <td>${emprestimo.taxaJuros}%</td>
                                <td>${emprestimo.parcelas}x</td>
                                <td>${emprestimo.dataContratacaoFormatada}</td>
                                <td>${emprestimo.status}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idEmprestimo" value="${emprestimo.idEmprestimo}"/>
                                        <input type="hidden" name="idCliente" value="${emprestimo.cliente.idCliente}"/>
                                        <input type="hidden" name="idConta" value="${emprestimo.conta.idConta}"/>
                                        <input type="hidden" name="valor" value="${emprestimo.valor}"/>
                                        <input type="hidden" name="taxaJuros" value="${emprestimo.taxaJuros}"/>
                                        <input type="hidden" name="parcelas" value="${emprestimo.parcelas}"/>
                                        <input type="hidden" name="dataContratacao" value="${emprestimo.dataContratacao}"/>
                                        <input type="hidden" name="status" value="${emprestimo.status}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idEmprestimo" value="${emprestimo.idEmprestimo}"/>
                                        <input type="hidden" name="idCliente" value="${emprestimo.cliente.idCliente}"/>
                                        <input type="hidden" name="idConta" value="${emprestimo.conta.idConta}"/>
                                        <input type="hidden" name="valor" value="${emprestimo.valor}"/>
                                        <input type="hidden" name="taxaJuros" value="${emprestimo.taxaJuros}"/>
                                        <input type="hidden" name="parcelas" value="${emprestimo.parcelas}"/>
                                        <input type="hidden" name="dataContratacao" value="${emprestimo.dataContratacao}"/>
                                        <input type="hidden" name="status" value="${emprestimo.status}"/>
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