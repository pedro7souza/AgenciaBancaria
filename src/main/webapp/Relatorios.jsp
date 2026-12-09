<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Central de Relatórios - Gestão Bancária</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <%@include file="Menu.jsp"%>
        <div class="container">
            <h1>Central de Relatórios Gerenciais</h1>

            <div class="tabela-wrapper" style="padding: 20px; margin-bottom: 25px;">
                <h2 style="color: #0F2C59; margin-bottom: 15px; font-size: 18px;">1. Relatórios em PDF (Abordagem 1 - JasperReports)</h2>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Relatório</th>
                            <th>Propósito Gerencial</th>
                            <th>Ação</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>1</td>
                            <td><strong>Consolidado de Saldos por Agência</strong></td>
                            <td>Volume total de depósitos, limites de cheque especial e contas ativas por agência e banco.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_agencias" target="_blank" class="btn-alterar" style="text-decoration: none; display: inline-block;">Gerar PDF</a></td>
                        </tr>
                        <tr>
                            <td>2</td>
                            <td><strong>Carteira de Empréstimos e Risco</strong></td>
                            <td>Contratos de crédito ativos, pagos e inadimplentes, taxas de juros e montante emprestado.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_emprestimos" target="_blank" class="btn-alterar" style="text-decoration: none; display: inline-block;">Gerar PDF</a></td>
                        </tr>
                        <tr>
                            <td>3</td>
                            <td><strong>Movimentações Financeiras por Tipo</strong></td>
                            <td>Consolidado de transações (PIX, TED, Depósito, Saque, Pagamento) para análise de fluxo de caixa.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_transacoes" target="_blank" class="btn-alterar" style="text-decoration: none; display: inline-block;">Gerar PDF</a></td>
                        </tr>
                        <tr>
                            <td>4</td>
                            <td><strong>Cartões Emitidos e Limites</strong></td>
                            <td>Distribuição de cartões ativos/bloqueados por bandeira, modalidade e limite de crédito concedido.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_cartoes" target="_blank" class="btn-alterar" style="text-decoration: none; display: inline-block;">Gerar PDF</a></td>
                        </tr>
                        <tr>
                            <td>5</td>
                            <td><strong>Quadro de Funcionários e Folha RH</strong></td>
                            <td>Colaboradores lotados por agência, cargos, datas de admissão e custo salarial mensal.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_funcionarios" target="_blank" class="btn-alterar" style="text-decoration: none; display: inline-block;">Gerar PDF</a></td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <div class="tabela-wrapper" style="padding: 20px;">
                <h2 style="color: #0F2C59; margin-bottom: 15px; font-size: 18px;">2. Relatórios em Planilha Excel (Abordagem 3 - Apache POI)</h2>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Relatório</th>
                            <th>Propósito Gerencial</th>
                            <th>Ação</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>6</td>
                            <td><strong>Ranking de Clientes por Patrimônio</strong></td>
                            <td>Correntistas ordenados por saldo consolidado e renda mensal para segmentação de clientes VIP.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_clientes" class="btn-salvar" style="text-decoration: none; display: inline-block; padding: 6px 12px; font-size: 13px;">Baixar Excel (.xlsx)</a></td>
                        </tr>
                        <tr>
                            <td>7</td>
                            <td><strong>Contas em Alerta e Saldo Negativo</strong></td>
                            <td>Contas bloqueadas, encerradas ou utilizando cheque especial para ação preventiva de cobrança.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_contas_alerta" class="btn-salvar" style="text-decoration: none; display: inline-block; padding: 6px 12px; font-size: 13px;">Baixar Excel (.xlsx)</a></td>
                        </tr>
                        <tr>
                            <td>8</td>
                            <td><strong>Mapeamento de Favorecidos PIX</strong></td>
                            <td>Agenda de beneficiários cadastrados pelos clientes e bancos de destino mais utilizados.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_beneficiarios" class="btn-salvar" style="text-decoration: none; display: inline-block; padding: 6px 12px; font-size: 13px;">Baixar Excel (.xlsx)</a></td>
                        </tr>
                        <tr>
                            <td>9</td>
                            <td><strong>Projeção Financeira de Empréstimos</strong></td>
                            <td>Cálculo do montante final com juros compostos e valor estimado das parcelas por contrato.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_emprestimos" class="btn-salvar" style="text-decoration: none; display: inline-block; padding: 6px 12px; font-size: 13px;">Baixar Excel (.xlsx)</a></td>
                        </tr>
                        <tr>
                            <td>10</td>
                            <td><strong>Auditoria de Usuários e Segurança</strong></td>
                            <td>Controle de usuários com acesso ao sistema e histórico de solicitações de redefinição de senha.</td>
                            <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_usuarios" class="btn-salvar" style="text-decoration: none; display: inline-block; padding: 6px 12px; font-size: 13px;">Baixar Excel (.xlsx)</a></td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </body>
</html>