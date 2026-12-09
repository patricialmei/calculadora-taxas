package br.com.treino.calculadora;

import java.math.BigDecimal;

/**
 * Lista fechada dos marketplaces atendidos e das taxas de cada um.
 * As taxas são inventadas (projeto de treino).
 */
public enum Marketplace {

    //            nome exibido      comissão (%)            tarifa fixa (R$)
    MERCADO_LIVRE("Mercado Livre", new BigDecimal("13"), new BigDecimal("6.00")),
    AMAZON       ("Amazon",        new BigDecimal("15"), new BigDecimal("5.00")),
    SHOPEE       ("Shopee",        new BigDecimal("14"), new BigDecimal("4.00")),
    MAGALU       ("Magalu",        new BigDecimal("16"), new BigDecimal("5.00"));

    private final String nome;
    private final BigDecimal comissaoPercentual;
    private final BigDecimal tarifaFixa;

    Marketplace(String nome, BigDecimal comissaoPercentual, BigDecimal tarifaFixa) {
        this.nome = nome;
        this.comissaoPercentual = comissaoPercentual;
        this.tarifaFixa = tarifaFixa;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getComissaoPercentual() {
        return comissaoPercentual;
    }

    public BigDecimal getTarifaFixa() {
        return tarifaFixa;
    }
}
