package br.com.treino.calculadora.web;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.treino.calculadora.CalculadoraTaxas;
import br.com.treino.calculadora.FormatoMoeda;
import br.com.treino.calculadora.Marketplace;
import br.com.treino.calculadora.ResultadoCalculo;

/**
 * O "atendente" da página web.
 * <ul>
 *   <li>GET (abrir a página): mostra o formulário vazio.</li>
 *   <li>POST (clicar em Calcular): lê o formulário, chama a CalculadoraTaxas e mostra o resultado.</li>
 * </ul>
 * <p>O endereço "" quer dizer "a raiz do site": {@code http://localhost:8080/calculadora-taxas/}</p>
 */
@WebServlet("")
public class CalculadoraServlet extends HttpServlet {

    private static final String PAGINA = "/WEB-INF/calculadora.jsp";

    private final CalculadoraTaxas calculadora = new CalculadoraTaxas();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        mostrarPagina(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // para ler acentos do formulário corretamente

        String precoDigitado = request.getParameter("preco");
        String marketplaceEscolhido = request.getParameter("marketplace");

        // Devolve o que foi digitado, para o formulário não "esvaziar" depois de calcular
        request.setAttribute("precoDigitado", precoDigitado);
        request.setAttribute("marketplaceEscolhido", marketplaceEscolhido);

        try {
            BigDecimal preco = lerPreco(precoDigitado);
            Marketplace marketplace = lerMarketplace(marketplaceEscolhido);

            // A regra de verdade fica na CalculadoraTaxas (inclusive o erro de preço <= 0)
            ResultadoCalculo r = calculadora.calcular(preco, marketplace);

            request.setAttribute("marketplaceNome", marketplace.getNome());
            request.setAttribute("comissaoPercentual", marketplace.getComissaoPercentual());
            request.setAttribute("preco", FormatoMoeda.formatar(r.precoVenda()));
            request.setAttribute("comissao", FormatoMoeda.formatar(r.comissao()));
            request.setAttribute("tarifaFixa", FormatoMoeda.formatar(r.tarifaFixa()));
            request.setAttribute("liquido", FormatoMoeda.formatar(r.valorLiquido()));
            request.setAttribute("pagaPraVender", r.vendedorPagaPraVender());
            request.setAttribute("temResultado", true);

        } catch (IllegalArgumentException erro) {
            request.setAttribute("erro", erro.getMessage());
        }

        mostrarPagina(request, response);
    }

    /**
     * Transforma o texto digitado em número.
     * Aceita "10,50", "10.50" e "1.234,56". Texto vazio ou que não é número vira erro.
     */
    private BigDecimal lerPreco(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Informe o preço de venda.");
        }
        String normalizado = texto.trim();
        if (normalizado.contains(",")) {
            // padrão brasileiro: ponto separa milhar, vírgula separa centavos
            normalizado = normalizado.replace(".", "").replace(",", ".");
        }
        try {
            return new BigDecimal(normalizado);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "O preço precisa ser um número, por exemplo 100,00.");
        }
    }

    /** Transforma o valor escolhido na lista (ex.: "AMAZON") no Marketplace correspondente. */
    private Marketplace lerMarketplace(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Escolha um marketplace.");
        }
        try {
            return Marketplace.valueOf(valor);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Marketplace desconhecido.");
        }
    }

    private void mostrarPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("marketplaces", Marketplace.values()); // opções da lista
        request.getRequestDispatcher(PAGINA).forward(request, response);
    }
}
