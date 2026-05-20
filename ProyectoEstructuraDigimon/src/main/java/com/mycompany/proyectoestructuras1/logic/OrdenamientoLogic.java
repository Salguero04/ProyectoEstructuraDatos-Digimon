package com.mycompany.proyectoestructuras1.logic;

import javax.swing.JTextArea;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class OrdenamientoLogic {

    public int[] generarArregloDemo() {
        return new int[]{450, 9500, 9800, 320, 7200, 1500, 6800, 850};
    }

    private void log(JTextArea rtbLog, String mensaje) {
        if (rtbLog != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            rtbLog.append("[" + time + "] " + mensaje + "\n");
            rtbLog.setCaretPosition(rtbLog.getDocument().getLength());
        }
    }

    public int[] burbujaConLog(int[] arr, JTextArea logArea) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Burbuja iniciado. Elementos: " + n);
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        
        for (int i = 0; i < n - 1; i++) {
            log(logArea, "[PASADA " + (i + 1) + "]");
            boolean cambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    log(logArea, "  Comparando [" + a[j] + "] vs [" + a[j + 1] + "] → INTERCAMBIO");
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    cambio = true;
                } else {
                    log(logArea, "  Comparando [" + a[j] + "] vs [" + a[j + 1] + "] → sin cambio");
                }
            }
            log(logArea, "  Estado: " + Arrays.toString(a));
            if (!cambio) {
                log(logArea, "  ✓ No hubo cambios → ordenamiento completo");
                break;
            }
        }
        log(logArea, "[RESULTADO] " + Arrays.toString(a));
        return a;
    }

    public int[] seleccionConLog(int[] arr, JTextArea logArea) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Selección iniciado.");
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[minIdx]) {
                    minIdx = j;
                }
            }
            log(logArea, "[PASADA " + (i + 1) + "] Mínimo encontrado: " + a[minIdx] + " en posición [" + minIdx + "]");
            if (minIdx != i) {
                int temp = a[i];
                a[i] = a[minIdx];
                a[minIdx] = temp;
                log(logArea, "  Intercambiando posición [" + i + "] con [" + minIdx + "]");
            }
            log(logArea, "  Estado: " + Arrays.toString(a));
        }
        log(logArea, "[RESULTADO] " + Arrays.toString(a));
        return a;
    }

    public int[] insercionConLog(int[] arr, JTextArea logArea) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Inserción iniciado.");
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        
        for (int i = 1; i < n; i++) {
            int clave = a[i];
            int j = i - 1;
            log(logArea, "[PASO " + i + "] Insertando valor " + clave);
            while (j >= 0 && a[j] > clave) {
                a[j + 1] = a[j];
                log(logArea, "  Desplazando " + a[j] + " una posición a la derecha");
                j--;
            }
            a[j + 1] = clave;
            log(logArea, "  Inserción en posición [" + (j + 1) + "]");
            log(logArea, "  Estado: " + Arrays.toString(a));
        }
        log(logArea, "[RESULTADO] " + Arrays.toString(a));
        return a;
    }

    public void quicksortConLog(int[] a, int bajo, int alto, JTextArea logArea) {
        if (bajo == 0 && alto == a.length - 1) {
            log(logArea, "[INICIO] Quicksort iniciado.");
            log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        }
        
        if (bajo < alto) {
            int pivote = a[alto];
            log(logArea, "[PIVOTE] Rango [" + bajo + " a " + alto + "] -> Pivote: " + pivote);
            int i = bajo - 1;
            for (int j = bajo; j < alto; j++) {
                if (a[j] <= pivote) {
                    i++;
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                    log(logArea, "  " + a[i] + " ≤ " + pivote + " → mover a la izquierda");
                }
            }
            int temp = a[i + 1];
            a[i + 1] = a[alto];
            a[alto] = temp;
            int pi = i + 1;
            log(logArea, "  Pivote colocado en [" + pi + "]. Estado parcial: " + Arrays.toString(a));
            
            quicksortConLog(a, bajo, pi - 1, logArea);
            quicksortConLog(a, pi + 1, alto, logArea);
        }
        
        if (bajo == 0 && alto == a.length - 1) {
            log(logArea, "[RESULTADO] " + Arrays.toString(a));
        }
    }
}
