package com.mycompany.proyectoestructuras1.logic;

import javax.swing.JTextArea;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class BusquedaLogic {

    private void log(JTextArea rtbLog, String mensaje) {
        if (rtbLog != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            rtbLog.append("[" + time + "] " + mensaje + "\n");
            rtbLog.setCaretPosition(rtbLog.getDocument().getLength());
        }
    }

    public int busquedaSecuencialConLog(String[] nombres, String buscar, JTextArea logArea) {
        log(logArea, "[INICIO] Buscando '" + buscar + "' en DigiPedia secuencialmente...");
        for (int i = 0; i < nombres.length; i++) {
            log(logArea, "  Posición [" + i + "]: " + nombres[i] + "...");
            if (nombres[i].equalsIgnoreCase(buscar)) {
                log(logArea, "  ✓ ¡ENCONTRADO! '" + buscar + "' está en la posición [" + i + "]");
                return i;
            }
            log(logArea, "  ✗ No es " + buscar + ", continuar");
        }
        log(logArea, "  ✗ '" + buscar + "' no está en la DigiPedia.");
        return -1;
    }

    public int busquedaBinariaConLog(int[] poderes, int objetivo, JTextArea logArea) {
        log(logArea, "[INICIO] Búsqueda Binaria. Arreglo debe estar ordenado. Verificando...");
        int bajo = 0;
        int alto = poderes.length - 1;
        int iteracion = 1;

        while (bajo <= alto) {
            int medio = (bajo + alto) / 2;
            log(logArea, "[ITERACIÓN " + iteracion + "] Bajo=" + bajo + ", Medio=" + medio + ", Alto=" + alto);
            log(logArea, "  Elemento central: " + poderes[medio]);

            if (poderes[medio] == objetivo) {
                log(logArea, "  ✓ ¡ENCONTRADO! Poder " + objetivo + " en posición [" + medio + "]");
                return medio;
            } else if (poderes[medio] < objetivo) {
                log(logArea, "  " + poderes[medio] + " < " + objetivo + " → buscar en mitad DERECHA");
                bajo = medio + 1;
            } else {
                log(logArea, "  " + poderes[medio] + " > " + objetivo + " → buscar en mitad IZQUIERDA");
                alto = medio - 1;
            }
            iteracion++;
        }
        log(logArea, "  ✗ Poder " + objetivo + " no encontrado en la DigiPedia.");
        return -1;
    }
}
