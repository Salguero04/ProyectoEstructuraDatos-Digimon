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

    private String getDigimonNameByPower(int power) {
        switch (power) {
            case 320: return "agumon";
            case 450: return "gabumon";
            case 850: return "garurumon";
            case 1500: return "greymon";
            case 6800: return "angemon";
            case 7200: return "patamon";
            case 9500: return "metalgarurumon";
            case 9800: return "wargreymon";
            default: return "desconocido";
        }
    }

    private void actualizarGrafico(int[] arr, javax.swing.JPanel panel) {
        if (panel == null) return;
        javax.swing.SwingUtilities.invokeLater(() -> {
            panel.removeAll();
            for (int val : arr) {
                javax.swing.JLabel lbl = new javax.swing.JLabel(String.valueOf(val), javax.swing.SwingConstants.CENTER);
                lbl.setPreferredSize(new java.awt.Dimension(70, 70));
                lbl.setOpaque(true);
                lbl.setBackground(new java.awt.Color(135, 206, 250));
                lbl.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.BLUE, 2));
                lbl.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
                
                // Intentar cargar la imagen
                String imgName = "/" + getDigimonNameByPower(val) + ".png";
                java.net.URL imgUrl = getClass().getResource(imgName);
                if (imgUrl != null) {
                    javax.swing.ImageIcon icon = new javax.swing.ImageIcon(imgUrl);
                    java.awt.Image img = icon.getImage();
                    java.awt.Image newimg = img.getScaledInstance(60, 60, java.awt.Image.SCALE_SMOOTH);
                    lbl.setIcon(new javax.swing.ImageIcon(newimg));
                    lbl.setText(""); // Ocultar el texto si hay imagen, o puedes dejarlo comentando esta linea
                    lbl.setBackground(java.awt.Color.WHITE); // Fondo blanco para imágenes transparentes
                }
                
                panel.add(lbl);
            }
            panel.revalidate();
            panel.repaint();
        });
        try {
            Thread.sleep(600); // Pausa de 600ms para animar visualmente
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int[] burbujaConLog(int[] arr, JTextArea logArea, javax.swing.JPanel panelGrafico) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Burbuja iniciado. Elementos: " + n);
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        actualizarGrafico(a, panelGrafico);
        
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
                    actualizarGrafico(a, panelGrafico);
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

    public int[] seleccionConLog(int[] arr, JTextArea logArea, javax.swing.JPanel panelGrafico) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Selección iniciado.");
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        actualizarGrafico(a, panelGrafico);
        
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
                actualizarGrafico(a, panelGrafico);
            }
            log(logArea, "  Estado: " + Arrays.toString(a));
        }
        log(logArea, "[RESULTADO] " + Arrays.toString(a));
        return a;
    }

    public int[] insercionConLog(int[] arr, JTextArea logArea, javax.swing.JPanel panelGrafico) {
        int[] a = arr.clone();
        int n = a.length;
        log(logArea, "[INICIO] Ordenamiento Inserción iniciado.");
        log(logArea, "Arreglo inicial: " + Arrays.toString(a));
        actualizarGrafico(a, panelGrafico);
        
        for (int i = 1; i < n; i++) {
            int clave = a[i];
            int j = i - 1;
            log(logArea, "[PASO " + i + "] Insertando valor " + clave);
            while (j >= 0 && a[j] > clave) {
                a[j + 1] = a[j];
                log(logArea, "  Desplazando " + a[j] + " una posición a la derecha");
                actualizarGrafico(a, panelGrafico);
                j--;
            }
            a[j + 1] = clave;
            log(logArea, "  Inserción en posición [" + (j + 1) + "]");
            actualizarGrafico(a, panelGrafico);
            log(logArea, "  Estado: " + Arrays.toString(a));
        }
        log(logArea, "[RESULTADO] " + Arrays.toString(a));
        return a;
    }

    public void quicksortConLog(int[] a, int bajo, int alto, JTextArea logArea, javax.swing.JPanel panelGrafico) {
        if (bajo == 0 && alto == a.length - 1) {
            log(logArea, "[INICIO] Quicksort iniciado.");
            log(logArea, "Arreglo inicial: " + Arrays.toString(a));
            actualizarGrafico(a, panelGrafico);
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
                    if (i != j) actualizarGrafico(a, panelGrafico);
                }
            }
            int temp = a[i + 1];
            a[i + 1] = a[alto];
            a[alto] = temp;
            int pi = i + 1;
            log(logArea, "  Pivote colocado en [" + pi + "]. Estado parcial: " + Arrays.toString(a));
            actualizarGrafico(a, panelGrafico);
            
            quicksortConLog(a, bajo, pi - 1, logArea, panelGrafico);
            quicksortConLog(a, pi + 1, alto, logArea, panelGrafico);
        }
        
        if (bajo == 0 && alto == a.length - 1) {
            log(logArea, "[RESULTADO] " + Arrays.toString(a));
            actualizarGrafico(a, panelGrafico);
        }
    }
}
