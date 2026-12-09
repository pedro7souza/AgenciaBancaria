<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Clientes</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Clientes</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idCliente" value="${idCliente}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Nome Completo:</label>
                            <input type="text" name="nome" value="${nome}" required/>
                        </div>

                        <div class="form-group">
                            <label>CPF:</label>
                            <input type="text" name="cpf" value="${cpf}" placeholder="000.000.000-00" required/>
                        </div>

                        <div class="form-group">
                            <label>E-mail:</label>
                            <input type="email" name="email" value="${email}" required/>
                        </div>

                        <div class="form-group">
                            <label>Telefone:</label>
                            <input type="text" name="telefone" value="${telefone}" placeholder="(35) 99999-0000" required/>
                        </div>

                        <div class="form-group">
                            <label>Cidade:</label>
                            <input type="text" name="cidade" value="${cidade}"/>
                        </div>

                        <div class="form-group">
                            <label>Renda Mensal (R$):</label>
                            <input type="number" step="0.01" name="rendaMensal" value="${rendaMensal}" required/>
                        </div>

                        <div class="form-group">
                            <label>Data de Cadastro:</label>
                            <input type="date" name="dataCadastro" value="${dataCadastro}" required/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaCliente}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CPF</th>
                            <th>E-MAIL</th>
                            <th>TELEFONE</th>
                            <th>CIDADE</th>
                            <th>RENDA</th>
                            <th>CADASTRO</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="cliente" items="${listaCliente}">
                            <tr>
                                <td>${cliente.idCliente}</td>
                                <td>${cliente.nome}</td>
                                <td>${cliente.cpf}</td>
                                <td>${cliente.email}</td>
                                <td>${cliente.telefone}</td>
                                <td>${cliente.cidade}</td>
                                <td>R$ ${cliente.rendaMensal}</td>
                                <td>${cliente.dataCadastroFormatada}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idCliente" value="${cliente.idCliente}"/>
                                        <input type="hidden" name="nome" value="${cliente.nome}"/>
                                        <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                                        <input type="hidden" name="email" value="${cliente.email}"/>
                                        <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                                        <input type="hidden" name="cidade" value="${cliente.cidade}"/>
                                        <input type="hidden" name="rendaMensal" value="${cliente.rendaMensal}"/>
                                        <input type="hidden" name="dataCadastro" value="${cliente.dataCadastro}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idCliente" value="${cliente.idCliente}"/>
                                        <input type="hidden" name="nome" value="${cliente.nome}"/>
                                        <input type="hidden" name="cpf" value="${cliente.cpf}"/>
                                        <input type="hidden" name="email" value="${cliente.email}"/>
                                        <input type="hidden" name="telefone" value="${cliente.telefone}"/>
                                        <input type="hidden" name="cidade" value="${cliente.cidade}"/>
                                        <input type="hidden" name="rendaMensal" value="${cliente.rendaMensal}"/>
                                        <input type="hidden" name="dataCadastro" value="${cliente.dataCadastro}"/>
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