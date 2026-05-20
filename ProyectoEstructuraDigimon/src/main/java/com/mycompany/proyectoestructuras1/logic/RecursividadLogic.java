package com.mycompany.proyectoestructuras1.logic;

import javax.swing.JTextArea;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RecursividadLogic {

    private void log(JTextArea rtbLog, String mensaje) {
        if (rtbLog != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            rtbLog.append("[" + time + "] " + mensaje + "\n");
            rtbLog.setCaretPosition(rtbLog.getDocument().getLength());
        }
    }

    public long factorialConLog(int n, int nivel, JTextArea rtbLog) {
        if (n < 0) {
            throw new IllegalArgumentException("No existe factorial de número negativo.");
        }
        if (n > 20) {
            throw new IllegalArgumentException("Valor demasiado grande. Máximo recomendado: 20.");
        }

        log(rtbLog, "  → Nivel " + nivel + ": " + n + " × Factorial(" + (n - 1) + ")...");
        if (n <= 1) {
            log(rtbLog, "  → Caso base alcanzado → retorna 1");
            return 1;
        }
        
        long resultadoParcial = factorialConLog(n - 1, nivel + 1, rtbLog);
        long resultadoFinal = n * resultadoParcial;
        log(rtbLog, "  ← Regreso nivel " + nivel + ": " + n + " × " + resultadoParcial + " = " + resultadoFinal);
        
        return resultadoFinal;
    }

    public long fibonacciConLog(int n, int nivel, JTextArea rtbLog) {
        if (n < 0) {
            throw new IllegalArgumentException("Posición no puede ser negativa.");
        }
        if (n > 30) {
            throw new IllegalArgumentException("Máximo recomendado: 30 (rendimiento).");
        }

        log(rtbLog, "  → Nivel " + nivel + ": Calculando Fib(" + n + ")");
        if (n == 0) {
            log(rtbLog, "  ← Regreso nivel " + nivel + ": Fib(0) = 0 (Caso base)");
            return 0;
        }
        if (n == 1) {
            log(rtbLog, "  ← Regreso nivel " + nivel + ": Fib(1) = 1 (Caso base)");
            return 1;
        }

        long n1 = fibonacciConLog(n - 1, nivel + 1, rtbLog);
        long n2 = fibonacciConLog(n - 2, nivel + 1, rtbLog);
        long resultado = n1 + n2;
        
        log(rtbLog, "  ← Regreso nivel " + nivel + ": Fib(" + n + ") = " + n1 + " + " + n2 + " = " + resultado);
        return resultado;
    }
}
