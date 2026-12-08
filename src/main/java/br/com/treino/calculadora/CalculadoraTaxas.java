package br.com.treino.calculadora;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * A regra de cálculo: recebe preço + marketplace e devolve o resultado.
 */
public class CalculadoraTaxas {

    private static final BigDecimal CEM = new BigDecimal("100");

    public ResultadoCalculo calcular(BigDecimal precoVenda, Marketplace marketplace) {
        // Regra 1: preço zero ou negativo não é calculado.
        if (precoVenda == null || precoVenda.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O preço de venda precisa ser maior que zero (informado: " + precoVenda + ").");
        }

        // comissão = preço × porcentagem ÷ 100, arredondada em 2 casas (centavos)
        BigDecimal comissao = precoVenda
                .multiply(marketplace.getComissaoPercentual())
                .divide(CEM, 2, RoundingMode.HALF_UP);

        BigDecimal tarifaFixa = marketplace.getTarifaFixa();

        // líquido = preço − comissão − tarifa fixa (pode dar negativo: ver regra 2)
        BigDecimal valorLiquido = precoVenda
                .subtract(comissao)
                .subtract(tarifaFixa)
                .setScale(2, RoundingMode.HALF_UP);

        return new ResultadoCalculo(marketplace, precoVenda, comissao, tarifaFixa, valorLiquido);
    }
}
