<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Transações</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Transações</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idTransacao" value="${idTransacao}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Tipo:</label>
                            <select name="tipo" required>
                                <option value="Deposito" ${tipo == 'Deposito' ? 'selected' : ''}>Depósito</option>
                                <option value="Saque" ${tipo == 'Saque' ? 'selected' : ''}>Saque</option>
                                <option value="Transferencia" ${tipo == 'Transferencia' ? 'selected' : ''}>Transferência</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Valor:</label>
                            <input type="number" step="0.01" name="valor" value="${valor}" required/>
                        </div>

                        <div class="form-group">
                            <label>Data/Hora:</label>
                            <input type="datetime-local" name="dataTransacao" value="${dataTransacao}"/>
                        </div>

                        <div class="form-group">
                            <label>Descrição:</label>
                            <input type="text" name="descricao" value="${descricao}" placeholder="Ex: Pagamento de conta"/>
                        </div>

                        <div class="form-group">
                            <label>Conta Origem:</label>
                            <select name="idContaOrigem" required>
                                <option value="">Selecione...</option>
                                <c:forEach var="conta" items="${listaContas}">
                                    <c:choose>
                                        <c:when test="${conta.idConta eq idContaOrigem}">
                                            <option selected value="${conta.idConta}">${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${conta.idConta}">${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Conta Destino:</label>
                            <select name="idContaDestino" required>
                                <option value="">Selecione...</option>
                                <c:forEach var="conta" items="${listaContas}">
                                    <c:choose>
                                        <c:when test="${conta.idConta eq idContaDestino}">
                                            <option selected value="${conta.idConta}">${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${conta.idConta}">${conta.numero} - ${conta.cliente.nome}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form id="cadastroForm" name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaTransacao}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>TIPO</th>
                            <th>VALOR</th>
                            <th>DATA</th>
                            <th>ORIGEM</th>
                            <th>DESTINO</th>
                            <th>DESCRIÇÃO</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="transacao" items="${listaTransacao}">
                            <tr>
                                <td>${transacao.idTransacao}</td>
                                <td>${transacao.tipo}</td>
                                <td>R$ ${transacao.valor}</td>
                                <td>${transacao.dataTransacaoFormatada}</td>
                                <td>${transacao.contaOrigem.numero} - ${transacao.contaOrigem.cliente.nome}</td>
                                <td>${transacao.contaDestino.numero} - ${transacao.contaDestino.cliente.nome}</td>
                                <td>${transacao.descricao}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idTransacao" value="${transacao.idTransacao}"/>
                                        <input type="hidden" name="idContaOrigem" value="${transacao.contaOrigem.idConta}"/>
                                        <input type="hidden" name="idContaDestino" value="${transacao.contaDestino.idConta}"/>
                                        <input type="hidden" name="tipo" value="${transacao.tipo}"/>
                                        <input type="hidden" name="valor" value="${transacao.valor}"/>
                                        <input type="hidden" name="descricao" value="${transacao.descricao}"/>
                                        <input type="hidden" name="dataTransacao" value="${transacao.dataTransacao}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idTransacao" value="${transacao.idTransacao}"/>
                                        <input type="hidden" name="idContaOrigem" value="${transacao.contaOrigem.idConta}"/>
                                        <input type="hidden" name="idContaDestino" value="${transacao.contaDestino.idConta}"/>
                                        <input type="hidden" name="tipo" value="${transacao.tipo}"/>
                                        <input type="hidden" name="valor" value="${transacao.valor}"/>
                                        <input type="hidden" name="descricao" value="${transacao.descricao}"/>
                                        <input type="hidden" name="dataTransacao" value="${transacao.dataTransacao}"/>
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