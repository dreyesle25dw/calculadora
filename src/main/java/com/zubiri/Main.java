package com.zubiri;

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        System.out.println("=== CALCULADORA ===");

        System.out.println("Suma: " + calculadora.suma(10, 5));
        System.out.println("Resta: " + calculadora.resta(10, 5));
        System.out.println("Multiplicación: " + calculadora.multiplicacion(10, 5));
    }
}
