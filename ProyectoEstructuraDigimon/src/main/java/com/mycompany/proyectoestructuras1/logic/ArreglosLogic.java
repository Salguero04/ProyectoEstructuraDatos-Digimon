package com.mycompany.proyectoestructuras1.logic;

import com.mycompany.proyectoestructuras1.models.Digimon;
import javax.swing.JTextArea;
import java.awt.Color;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ArreglosLogic {
    private Digimon[] equipo;
    private int count;

    public ArreglosLogic() {
        this.equipo = new Digimon[6];
        this.count = 0;
    }

    public Digimon[] getEquipo() {
        return equipo;
    }

    public int getCount() {
        return count;
    }

    private void log(JTextArea rtbLog, String mensaje) {
        if (rtbLog != null) {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            rtbLog.append("[" + time + "] " + mensaje + "\n");
            // Auto-scroll to bottom
            rtbLog.setCaretPosition(rtbLog.getDocument().getLength());
        }
    }

    public boolean insertar(Digimon d, JTextArea rtbLog) throws Exception {
        if (count >= equipo.length) {
            throw new Exception("El equipo Digimon está completo (máx 6).");
        }
        if (d.getNombre() == null || d.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del Digimon no puede estar vacío.");
        }
        if (d.getNivel() < 1 || d.getNivel() > 100) {
            throw new IllegalArgumentException("El nivel debe estar entre 1 y 100.");
        }
        
        equipo[count] = d;
        log(rtbLog, "[INSERTAR] " + d.getNombre() + " agregado en posición [" + count + "]");
        count++;
        return true;
    }

    public boolean eliminar(int posicion, JTextArea rtbLog) throws Exception {
        if (posicion < 0 || posicion >= count) {
            throw new IndexOutOfBoundsException("Posición inválida.");
        }
        String nombreEliminado = equipo[posicion].getNombre();
        
        for (int i = posicion; i < count - 1; i++) {
            equipo[i] = equipo[i + 1];
        }
        equipo[count - 1] = null;
        count--;
        log(rtbLog, "[ELIMINAR] " + nombreEliminado + " eliminado de posición [" + posicion + "]. Desplazando elementos... OK.");
        return true;
    }

    public boolean modificar(int posicion, Digimon nuevo, JTextArea rtbLog) throws Exception {
        if (posicion < 0 || posicion >= count) {
            throw new IndexOutOfBoundsException("Posición inválida.");
        }
        String nombreAntiguo = equipo[posicion].getNombre();
        equipo[posicion] = nuevo;
        log(rtbLog, "[MODIFICAR] Posición [" + posicion + "] actualizada de " + nombreAntiguo + " a " + nuevo.getNombre());
        return true;
    }

    public int buscar(String nombre, JTextArea rtbLog) {
        log(rtbLog, "[BUSCAR] Iniciando búsqueda secuencial de: " + nombre);
        for (int i = 0; i < count; i++) {
            if (equipo[i].getNombre().equalsIgnoreCase(nombre)) {
                log(rtbLog, "  ✓ ¡ENCONTRADO! '" + nombre + "' está en la posición [" + i + "]");
                return i;
            }
        }
        log(rtbLog, "  ✗ No se encontró a '" + nombre + "' en el equipo.");
        return -1;
    }
}
