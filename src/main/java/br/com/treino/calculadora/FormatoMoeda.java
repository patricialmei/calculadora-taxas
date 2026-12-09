package br.com.treino.calculadora;

import java.math.BigDecimal;
import java.util.Locale;

/**
 * Formata valores em dinheiro no padrão brasileiro: R$ 1.234,56
 * Usada pelo App (terminal) e pela página web, para as duas mostrarem igual.
 */
public final class FormatoMoeda {

    private static final Locale BRASIL = Locale.of("pt", "BR");

    private FormatoMoeda() {
        // só tem método estático; ninguém precisa criar um objeto desta classe
    }

    public static String formatar(BigDecimal valor) {
        return String.format(BRASIL, "R$ %,.2f", valor);
    }
}
