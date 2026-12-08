package br.com.treino.calculadora;

import java.math.BigDecimal;
import java.util.Locale;

public class App {

    private static final Locale BRASIL = Locale.of("pt", "BR");

    public static void main(String[] args) {
        System.out.println("Olá! Esta é a calculadora da Paty.");

        CalculadoraTaxas calculadora = new CalculadoraTaxas();

        mostrarExemplo(calculadora, new BigDecimal("100.00"));
        mostrarExemplo(calculadora, new BigDecimal("5.00"));
    }

    /** Calcula e mostra na tela o resultado dos 3 marketplaces para um preço. */
    private static void mostrarExemplo(CalculadoraTaxas calculadora, BigDecimal preco) {
        System.out.println();
        System.out.println("=== Preço de venda: " + dinheiro(preco) + " ===");

        for (Marketplace marketplace : Marketplace.values()) {
            try {
                ResultadoCalculo r = calculadora.calcular(preco, marketplace);

                System.out.println(marketplace.getNome()
                        + " | comissão (" + marketplace.getComissaoPercentual() + "%): " + dinheiro(r.comissao())
                        + " | tarifa fixa: " + dinheiro(r.tarifaFixa())
                        + " | líquido: " + dinheiro(r.valorLiquido()));

                if (r.vendedorPagaPraVender()) {
                    System.out.println("   ATENÇÃO: o vendedor está pagando pra vender neste marketplace!");
                }
            } catch (IllegalArgumentException erro) {
                System.out.println("ERRO: " + erro.getMessage());
                return; // o preço é o mesmo pros 3, então não adianta tentar os outros
            }
        }
    }

    /** Formata um valor no padrão brasileiro: R$ 1.234,56 */
    private static String dinheiro(BigDecimal valor) {
        return String.format(BRASIL, "R$ %,.2f", valor);
    }
}
