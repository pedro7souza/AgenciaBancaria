<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Funcionários</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Cadastro de Funcionários</h1>

            <div class="card-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                    <input type="hidden" name="opcao" value="${opcao}"/>
                    <input type="hidden" name="idFuncionario" value="${idFuncionario}"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label>Agência de Lotação:</label>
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
                            <label>Nome Completo:</label>
                            <input type="text" name="nome" value="${nome}" required/>
                        </div>

                        <div class="form-group">
                            <label>CPF:</label>
                            <input type="text" name="cpf" value="${cpf}" placeholder="000.000.000-00" required/>
                        </div>

                        <div class="form-group">
                            <label>Cargo:</label>
                            <select name="cargo" required>
                                <option value="Gerente Geral" ${cargo eq 'Gerente Geral' ? 'selected' : ''}>Gerente Geral</option>
                                <option value="Gerente de Contas" ${cargo eq 'Gerente de Contas' ? 'selected' : ''}>Gerente de Contas</option>
                                <option value="Caixa" ${cargo eq 'Caixa' ? 'selected' : ''}>Caixa</option>
                                <option value="Atendente" ${cargo eq 'Atendente' ? 'selected' : ''}>Atendente</option>
                                <option value="Analista de Credito" ${cargo eq 'Analista de Credito' ? 'selected' : ''}>Analista de Crédito</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Salário (R$):</label>
                            <input type="number" step="0.01" name="salario" value="${salario}" required/>
                        </div>

                        <div class="form-group">
                            <label>Data de Admissão:</label>
                            <input type="date" name="dataAdmissao" value="${dataAdmissao}" required/>
                        </div>
                    </div>

                    <div class="botoes-acao">
                        <input type="submit" value="Salvar" name="Salvar" class="btn-salvar"/>
                </form>

                <form name="cadastroCancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                        <input type="hidden" name="opcao" value="cancelar">
                        <input type="submit" value="Cancelar" name="btnCancelar" class="btn-cancelar">
                </form>
                    </div>
            </div>

            <c:if test="${not empty mensagem}">
                <div class="mensagem-alerta">${mensagem}</div>
            </c:if>

            <c:if test="${not empty listaFuncionario}">
                <div class="tabela-wrapper">
                    <table>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>AGÊNCIA</th>
                            <th>NOME</th>
                            <th>CPF</th>
                            <th>CARGO</th>
                            <th>SALÁRIO</th>
                            <th>ADMISSÃO</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                        <c:forEach var="funcionario" items="${listaFuncionario}">
                            <tr>
                                <td>${funcionario.idFuncionario}</td>
                                <td>${funcionario.agencia.numero} - ${funcionario.agencia.nomeAgencia}</td>
                                <td>${funcionario.nome}</td>
                                <td>${funcionario.cpf}</td>
                                <td>${funcionario.cargo}</td>
                                <td>R$ ${funcionario.salario}</td>
                                <td>${funcionario.dataAdmissaoFormatada}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="idFuncionario" value="${funcionario.idFuncionario}"/>
                                        <input type="hidden" name="idAgencia" value="${funcionario.agencia.idAgencia}"/>
                                        <input type="hidden" name="nome" value="${funcionario.nome}"/>
                                        <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                                        <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                                        <input type="hidden" name="salario" value="${funcionario.salario}"/>
                                        <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
                                        <button type="submit" class="btn-alterar">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="idFuncionario" value="${funcionario.idFuncionario}"/>
                                        <input type="hidden" name="idAgencia" value="${funcionario.agencia.idAgencia}"/>
                                        <input type="hidden" name="nome" value="${funcionario.nome}"/>
                                        <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                                        <input type="hidden" name="cargo" value="${funcionario.cargo}"/>
                                        <input type="hidden" name="salario" value="${funcionario.salario}"/>
                                        <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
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