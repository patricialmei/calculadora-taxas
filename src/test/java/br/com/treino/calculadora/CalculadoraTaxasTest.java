package br.com.treino.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/**
 * Testes automáticos da CalculadoraTaxas.
 * Cada método com @Test é um teste: prepara, executa e confere.
 */
class CalculadoraTaxasTest {

    private final CalculadoraTaxas calculadora = new CalculadoraTaxas();

    // ---------- Cálculo com R$ 100,00 ----------

    @Test
    void mercadoLivreCom100Reais() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("100.00"), Marketplace.MERCADO_LIVRE);

        assertEquals(new BigDecimal("13.00"), r.comissao(), "comissão");
        assertEquals(new BigDecimal("6.00"), r.tarifaFixa(), "tarifa fixa");
        assertEquals(new BigDecimal("81.00"), r.valorLiquido(), "líquido");
        assertFalse(r.vendedorPagaPraVender(), "não deveria ter aviso");
    }

    @Test
    void amazonCom100Reais() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("100.00"), Marketplace.AMAZON);

        assertEquals(new BigDecimal("15.00"), r.comissao(), "comissão");
        assertEquals(new BigDecimal("5.00"), r.tarifaFixa(), "tarifa fixa");
        assertEquals(new BigDecimal("80.00"), r.valorLiquido(), "líquido");
        assertFalse(r.vendedorPagaPraVender(), "não deveria ter aviso");
    }

    @Test
    void shopeeCom100Reais() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("100.00"), Marketplace.SHOPEE);

        assertEquals(new BigDecimal("14.00"), r.comissao(), "comissão");
        assertEquals(new BigDecimal("4.00"), r.tarifaFixa(), "tarifa fixa");
        assertEquals(new BigDecimal("82.00"), r.valorLiquido(), "líquido");
        assertFalse(r.vendedorPagaPraVender(), "não deveria ter aviso");
    }

    // ---------- Líquido negativo com R$ 5,00 (regra 2) ----------

    @Test
    void mercadoLivreCom5ReaisVendedorPagaPraVender() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("5.00"), Marketplace.MERCADO_LIVRE);

        assertEquals(new BigDecimal("-1.65"), r.valorLiquido(), "líquido");
        assertTrue(r.vendedorPagaPraVender(), "deveria ter aviso");
    }

    @Test
    void amazonCom5ReaisVendedorPagaPraVender() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("5.00"), Marketplace.AMAZON);

        assertEquals(new BigDecimal("-0.75"), r.valorLiquido(), "líquido");
        assertTrue(r.vendedorPagaPraVender(), "deveria ter aviso");
    }

    @Test
    void shopeeCom5ReaisAindaSobraDinheiro() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("5.00"), Marketplace.SHOPEE);

        assertEquals(new BigDecimal("0.30"), r.valorLiquido(), "líquido");
        assertFalse(r.vendedorPagaPraVender(), "não deveria ter aviso");
    }

    // ---------- Magalu (16% + R$ 5,00) ----------

    @Test
    void magaluCom100Reais() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("100.00"), Marketplace.MAGALU);

        assertEquals(new BigDecimal("16.00"), r.comissao(), "comissão");
        assertEquals(new BigDecimal("5.00"), r.tarifaFixa(), "tarifa fixa");
        assertEquals(new BigDecimal("79.00"), r.valorLiquido(), "líquido");
        assertFalse(r.vendedorPagaPraVender(), "não deveria ter aviso");
    }

    @Test
    void magaluCom5ReaisVendedorPagaPraVender() {
        ResultadoCalculo r = calculadora.calcular(new BigDecimal("5.00"), Marketplace.MAGALU);

        assertEquals(new BigDecimal("0.80"), r.comissao(), "comissão");
        assertEquals(new BigDecimal("-0.80"), r.valorLiquido(), "líquido");
        assertTrue(r.vendedorPagaPraVender(), "deveria ter aviso");
    }

    // ---------- Preço zero ou negativo dá erro (regra 1) ----------

    @Test
    void precoZeroDaErro() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcular(BigDecimal.ZERO, Marketplace.AMAZON));

        assertTrue(erro.getMessage().contains("maior que zero"), "mensagem do erro");
    }

    @Test
    void precoNegativoDaErro() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcular(new BigDecimal("-10.00"), Marketplace.AMAZON));

        assertTrue(erro.getMessage().contains("maior que zero"), "mensagem do erro");
    }
}
