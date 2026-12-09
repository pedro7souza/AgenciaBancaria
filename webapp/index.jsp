<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sistema de Gestão Bancária</title>
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <div class="hero-banner">
                <h2>Sistema Integrado de Gestão Bancária</h2>
                <p>Controle completo de instituições financeiras, agências, clientes, contas correntes, cartões, empréstimos e movimentações.</p>
            </div>

            <div class="grid-modulos">
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/BancoControlador?opcao=cancelar">
                    <h3>Bancos</h3>
                    <p>Cadastro de instituições financeiras, códigos FEBRABAN e ISPB.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/AgenciaControlador?opcao=cancelar">
                    <h3>Agências</h3>
                    <p>Gerenciamento das unidades bancárias vinculadas a cada banco.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">
                    <h3>Clientes</h3>
                    <p>Base cadastral de correntistas, renda mensal e dados de contato.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">
                    <h3>Funcionários</h3>
                    <p>Equipe interna das agências, cargos e controle salarial.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/ContaControlador?opcao=cancelar">
                    <h3>Contas</h3>
                    <p>Abertura de contas correntes, poupança, saldos e limites.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/CartaoControlador?opcao=cancelar">
                    <h3>Cartões</h3>
                    <p>Emissão e controle de cartões de débito, crédito e múltiplos.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/EmprestimoControlador?opcao=cancelar">
                    <h3>Empréstimos</h3>
                    <p>Contratos de crédito, taxas de juros, parcelas e adimplência.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/TransacaoControlador?opcao=cancelar">
                    <h3>Transações</h3>
                    <p>Registro de depósitos, saques, transferências e operações PIX.</p>
                </a>
                <a class="modulo-card" href="${pageContext.request.contextPath}${URL_BASE}/BeneficiarioControlador?opcao=cancelar">
                    <h3>Favorecidos</h3>
                    <p>Agenda de beneficiários e chaves PIX cadastradas pelos clientes.</p>
                </a>
            </div>
        </div>
    </body>
</html>