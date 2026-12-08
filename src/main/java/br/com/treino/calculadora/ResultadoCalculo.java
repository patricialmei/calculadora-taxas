package br.com.treino.calculadora;

import java.math.BigDecimal;

/**
 * "Pacote" com a resposta de um cálculo: tudo o que a calculadora devolve de uma vez.
 */
public record ResultadoCalculo(
        Marketplace marketplace,
        BigDecimal precoVenda,
        BigDecimal comissao,
        BigDecimal tarifaFixa,
        BigDecimal valorLiquido) {

    /** Regra 2: líquido negativo significa que o vendedor está pagando pra vender. */
    public boolean vendedorPagaPraVender() {
        return valorLiquido.compareTo(BigDecimal.ZERO) < 0;
    }
}
