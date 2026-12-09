<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Cartões</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Cartões</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idCartao" value="${idCartao}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Conta Vinculada:</label>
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
                            <label>Número do Cartão:</label>
                            <input type="text" name="numero" value="${numero}" placeholder="0000-0000-0000-0000" required/>
                        </div>

                        <div class="form-group">
                            <label>Tipo de Cartão:</label>
                            <select name="tipo" required>
                                <option value="Debito" ${tipo eq 'Debito' ? 'selected' : ''}>Débito</option>
                                <option value="Credito" ${tipo eq 'Credito' ? 'selected' : ''}>Crédito</option>
                                <option value="Multiplo" ${tipo eq 'Multiplo' ? 'selected' : ''}>Múltiplo</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Bandeira:</label>
                            <select name="bandeira" required>
                                <option value="Visa" ${bandeira eq 'Visa' ? 'selected' : ''}>Visa</option>
                                <option value="Mastercard" ${bandeira eq 'Mastercard' ? 'selected' : ''}>Mastercard</option>
                                <option value="Elo" ${bandeira eq 'Elo' ? 'selected' : ''}>Elo</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Limite de Crédito (R$):</label>
                            <input type="number" step="0.01" name="limiteCredito" value="${limiteCredito}" required/>
                        </div>

                        <div class="form-group">
                            <label>Data de Validade:</label>
                            <input type="date" name="validade" value="${validade}" required/>
                        </div>

                        <div class="form-group">
                            <label>Status:</label>
                            <select name="status" required>
                                <option value="Ativo" ${status eq 'Ativo' ? 'selected' : ''}>Ativo</option>
                                <option value="Bloqueado" ${status eq 'Bloqueado' ? 'selected' : ''}>Bloqueado</option>
                                <option value="Cancelado" ${status eq 'Cancelado' ? 'selected' : ''}>Cancelado</option>
                            </select>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaCartao}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>CONTA / TITULAR</th>
                            <th>NÚMERO</th>
                            <th>TIPO</th>
                            <th>BANDEIRA</th>
                            <th>LIMITE</th>
                            <th>VALIDADE</th>
                            <th>STATUS</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="cartao" items="${listaCartao}">
                            <tr>
                                <td>${cartao.idCartao}</td>
                                <td>${cartao.conta.numero} - ${cartao.conta.cliente.nome}</td>
                                <td>${cartao.numero}</td>
                                <td>${cartao.tipo}</td>
                                <td>${cartao.bandeira}</td>
                                <td>R$ ${cartao.limiteCredito}</td>
                                <td>${cartao.validadeFormatada}</td>
                                <td>${cartao.status}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idCartao" value="${cartao.idCartao}"/>
                                        <input type="hidden" name="idConta" value="${cartao.conta.idConta}"/>
                                        <input type="hidden" name="numero" value="${cartao.numero}"/>
                                        <input type="hidden" name="tipo" value="${cartao.tipo}"/>
                                        <input type="hidden" name="bandeira" value="${cartao.bandeira}"/>
                                        <input type="hidden" name="limiteCredito" value="${cartao.limiteCredito}"/>
                                        <input type="hidden" name="validade" value="${cartao.validade}"/>
                                        <input type="hidden" name="status" value="${cartao.status}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idCartao" value="${cartao.idCartao}"/>
                                        <input type="hidden" name="idConta" value="${cartao.conta.idConta}"/>
                                        <input type="hidden" name="numero" value="${cartao.numero}"/>
                                        <input type="hidden" name="tipo" value="${cartao.tipo}"/>
                                        <input type="hidden" name="bandeira" value="${cartao.bandeira}"/>
                                        <input type="hidden" name="limiteCredito" value="${cartao.limiteCredito}"/>
                                        <input type="hidden" name="validade" value="${cartao.validade}"/>
                                        <input type="hidden" name="status" value="${cartao.status}"/>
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