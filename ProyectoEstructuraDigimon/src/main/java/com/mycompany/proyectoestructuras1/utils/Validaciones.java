package com.mycompany.proyectoestructuras1.utils;

public class Validaciones {

    public static boolean esNumeroEntero(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean estaEnRango(int valor, int min, int max) {
        return valor >= min && valor <= max;
    }

    public static boolean esCadenaVacia(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    public static boolean esPosicionValida(int pos, int count) {
        return pos >= 0 && pos < count;
    }
}
