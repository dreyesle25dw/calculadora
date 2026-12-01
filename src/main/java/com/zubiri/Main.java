package com.zubiri;

public final class Main {

    /** Primer número utilizado en las operaciones. */
    private static final int PRIMER_NUMERO = 10;

    /** Segundo número utilizado en las operaciones. */
    private static final int SEGUNDO_NUMERO = 5;

    private Main() {
    }

    /**
     * Punto de entrada de la aplicación.
     * @param args argumentos de ejecución
     */
    public static void main(final String[] args) {
        final Calculadora calculadora = new Calculadora();

        System.out.println("=== CALCULADORA ===");
        System.out.println("Suma: "
                + calculadora.suma(PRIMER_NUMERO, SEGUNDO_NUMERO));
        System.out.println("Resta: "
                + calculadora.resta(PRIMER_NUMERO, SEGUNDO_NUMERO));
        System.out.println("Multiplicacion: "
                + calculadora.multiplicacion(
                        PRIMER_NUMERO, SEGUNDO_NUMERO));
    }
}
