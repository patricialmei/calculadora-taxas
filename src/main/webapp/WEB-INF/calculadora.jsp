<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  A página da calculadora. Os ${...} são os "buracos" que o Servlet preenche.
  c:out escreve um valor com segurança (se alguém digitar código HTML, ele aparece como texto).
--%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Calculadora de Taxas</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f5f7; margin: 0; padding: 24px 16px; color: #222; }
        .caixa { max-width: 480px; margin: 0 auto; background: #fff; border-radius: 8px; padding: 24px;
                 box-shadow: 0 1px 4px rgba(0,0,0,.1); }
        h1 { font-size: 22px; margin-top: 0; }
        label { display: block; font-weight: bold; margin: 16px 0 6px; }
        input, select { width: 100%; padding: 10px; font-size: 16px; box-sizing: border-box;
                        border: 1px solid #bbb; border-radius: 4px; }
        button { margin-top: 20px; width: 100%; padding: 12px; font-size: 16px; border: 0; border-radius: 4px;
                 background: #2d6cdf; color: #fff; cursor: pointer; }
        button:hover { background: #1f55b8; }
        .erro { margin-top: 20px; padding: 12px; border-radius: 4px; background: #fdecea; color: #a12622; }
        .resultado { margin-top: 24px; }
        .resultado table { width: 100%; border-collapse: collapse; }
        .resultado td { padding: 8px 0; border-bottom: 1px solid #eee; }
        .resultado td.valor { text-align: right; }
        .liquido td { font-weight: bold; font-size: 18px; border-bottom: 0; }
        .negativo { color: #a12622; }
        .aviso { margin-top: 12px; padding: 12px; border-radius: 4px; background: #fff4e5; color: #8a4b00; }
    </style>
</head>
<body>
<div class="caixa">
    <h1>Calculadora de Taxas de Marketplace</h1>

    <form method="post" action="${pageContext.request.contextPath}/">
        <label for="preco">Preço de venda (R$)</label>
        <input id="preco" name="preco" type="text" inputmode="decimal" placeholder="Ex.: 100,00"
               value="<c:out value='${precoDigitado}'/>">

        <label for="marketplace">Marketplace</label>
        <select id="marketplace" name="marketplace">
            <c:forEach var="m" items="${marketplaces}">
                <option value="${m}" ${m.name() eq marketplaceEscolhido ? 'selected' : ''}>
                    <c:out value="${m.nome}"/>
                </option>
            </c:forEach>
        </select>

        <button type="submit">Calcular</button>
    </form>

    <c:if test="${not empty erro}">
        <div class="erro">ERRO: <c:out value="${erro}"/></div>
    </c:if>

    <c:if test="${temResultado}">
        <div class="resultado">
            <table>
                <tr><td>Marketplace</td><td class="valor"><c:out value="${marketplaceNome}"/></td></tr>
                <tr><td>Preço de venda</td><td class="valor">${preco}</td></tr>
                <tr><td>Comissão (${comissaoPercentual}%)</td><td class="valor">- ${comissao}</td></tr>
                <tr><td>Tarifa fixa</td><td class="valor">- ${tarifaFixa}</td></tr>
                <tr class="liquido">
                    <td>Líquido pro vendedor</td>
                    <td class="valor ${pagaPraVender ? 'negativo' : ''}">${liquido}</td>
                </tr>
            </table>

            <c:if test="${pagaPraVender}">
                <div class="aviso">ATENÇÃO: o vendedor está pagando pra vender neste marketplace!</div>
            </c:if>
        </div>
    </c:if>
</div>
</body>
</html>
