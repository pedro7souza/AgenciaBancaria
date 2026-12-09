<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
<nav>
    <ul>
        <li><a href="${pageContext.request.contextPath}/index.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/BancoControlador?opcao=cancelar">BANCOS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador?opcao=cancelar">AGÊNCIAS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTES</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONÁRIOS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ContaControlador?opcao=cancelar">CONTAS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador?opcao=cancelar">CARTÕES</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador?opcao=cancelar">EMPRÉSTIMOS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador?opcao=cancelar">TRANSAÇÕES</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador?opcao=cancelar">FAVORECIDOS</a></li>
        <li><a href="${pageContext.request.contextPath}/Relatorios.jsp" style="color: #FDE047;">RELATÓRIOS</a></li>
        <c:choose>
            <c:when test="${not empty sessionScope.usuarioLogado}">
                <li style="margin-left: auto;">
                    <a href="${pageContext.request.contextPath}/logOut.jsp" style="color: #6EE7B7;">
                        LOGOUT (${sessionScope.usuarioLogado.nomeUsuario})
                    </a>
                </li>
            </c:when>
            <c:otherwise>
                <li style="margin-left: auto;">
                    <a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a>
                </li>
            </c:otherwise>
        </c:choose>
    </ul>
</nav>