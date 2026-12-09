<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Contas</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Contas Bancárias</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ContaControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idConta" value="${idConta}"/>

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
                            <label>Agência:</label>
                            <select name="idAgencia" required>
                                <c:forEach var="agencia" items="${listaAgencia}">
                                    <c:choose>
                                        <c:when test="${agencia.idAgencia eq idAgencia}">
                                            <option selected value="${agencia.idAgencia}">${agencia.numero} - ${agencia.nomeAgencia}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${agencia.idAgencia}">${agencia.numero} - ${agencia.nomeAgencia}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Número da Conta:</label>
                            <input type="text" name="numero" value="${numero}" placeholder="Ex: 10001-1" required/>
                        </div>

                        <div class="form-group">
                            <label>Tipo de Conta:</label>
                            <select name="tipo" required>
                                <option value="Corrente" ${tipo eq 'Corrente' ? 'selected' : ''}>Corrente</option>
                                <option value="Poupanca" ${tipo eq 'Poupanca' ? 'selected' : ''}>Poupança</option>
                                <option value="Salario" ${tipo eq 'Salario' ? 'selected' : ''}>Salário</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Saldo Inicial (R$):</label>
                            <input type="number" step="0.01" name="saldo" value="${saldo}" required/>
                        </div>

                        <div class="form-group">
                            <label>Limite Cheque Especial (R$):</label>
                            <input type="number" step="0.01" name="limiteCheque" value="${limiteCheque}" required/>
                        </div>

                        <div class="form-group">
                            <label>Status:</label>
                            <select name="status" required>
                                <option value="Ativa" ${status eq 'Ativa' ? 'selected' : ''}>Ativa</option>
                                <option value="Bloqueada" ${status eq 'Bloqueada' ? 'selected' : ''}>Bloqueada</option>
                                <option value="Encerrada" ${status eq 'Encerrada' ? 'selected' : ''}>Encerrada</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Data de Abertura:</label>
                            <input type="date" name="dataAbertura" value="${dataAbertura}" required/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ContaControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaConta}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>CLIENTE</th>
                            <th>AGÊNCIA</th>
                            <th>NÚMERO</th>
                            <th>TIPO</th>
                            <th>SALDO</th>
                            <th>LIMITE</th>
                            <th>STATUS</th>
                            <th>ABERTURA</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="conta" items="${listaConta}">
                            <tr>
                                <td>${conta.idConta}</td>
                                <td>${conta.cliente.nome}</td>
                                <td>${conta.agencia.numero} - ${conta.agencia.nomeAgencia}</td>
                                <td>${conta.numero}</td>
                                <td>${conta.tipo}</td>
                                <td>R$ ${conta.saldo}</td>
                                <td>R$ ${conta.limiteCheque}</td>
                                <td>${conta.status}</td>
                                <td>${conta.dataAberturaFormatada}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ContaControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idConta" value="${conta.idConta}"/>
                                        <input type="hidden" name="idCliente" value="${conta.cliente.idCliente}"/>
                                        <input type="hidden" name="idAgencia" value="${conta.agencia.idAgencia}"/>
                                        <input type="hidden" name="numero" value="${conta.numero}"/>
                                        <input type="hidden" name="tipo" value="${conta.tipo}"/>
                                        <input type="hidden" name="saldo" value="${conta.saldo}"/>
                                        <input type="hidden" name="limiteCheque" value="${conta.limiteCheque}"/>
                                        <input type="hidden" name="status" value="${conta.status}"/>
                                        <input type="hidden" name="dataAbertura" value="${conta.dataAbertura}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ContaControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idConta" value="${conta.idConta}"/>
                                        <input type="hidden" name="idCliente" value="${conta.cliente.idCliente}"/>
                                        <input type="hidden" name="idAgencia" value="${conta.agencia.idAgencia}"/>
                                        <input type="hidden" name="numero" value="${conta.numero}"/>
                                        <input type="hidden" name="tipo" value="${conta.tipo}"/>
                                        <input type="hidden" name="saldo" value="${conta.saldo}"/>
                                        <input type="hidden" name="limiteCheque" value="${conta.limiteCheque}"/>
                                        <input type="hidden" name="status" value="${conta.status}"/>
                                        <input type="hidden" name="dataAbertura" value="${conta.dataAbertura}"/>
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