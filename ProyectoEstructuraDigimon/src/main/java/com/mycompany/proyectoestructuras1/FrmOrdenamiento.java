package com.mycompany.proyectoestructuras1;

import com.mycompany.proyectoestructuras1.logic.OrdenamientoLogic;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class FrmOrdenamiento extends JFrame {

    private OrdenamientoLogic logica;
    private JTextArea rtbLog;
    private JPanel pnlVisualizacion;

    public FrmOrdenamiento() {
        logica = new OrdenamientoLogic();

        setTitle("PROYECTO DE ESTRUCTURA DE DATOS - ORDENAMIENTO");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Lateral Izquierdo (Menú)
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(220, 230, 245));
        menuPanel.setPreferredSize(new Dimension(200, 0));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton btnBurbuja = crearBotonMenu("Método Burbuja");
        JButton btnSeleccion = crearBotonMenu("Método Selección");
        JButton btnInsercion = crearBotonMenu("Método Inserción");
        JButton btnQuicksort = crearBotonMenu("Método Quicksort");
        JButton btnSalir = crearBotonMenu("Salir");

        menuPanel.add(btnBurbuja);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnSeleccion);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnInsercion);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnQuicksort);
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnSalir);

        // Panel Central
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        JLabel lblCentral = new JLabel("El Torneo Digital", SwingConstants.CENTER);
        lblCentral.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblCentral.setForeground(new Color(0, 102, 204));
        lblCentral.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        // Console Log Panel (Abajo)
        rtbLog = new JTextArea();
        rtbLog.setBackground(new Color(20, 20, 40));
        rtbLog.setForeground(Color.CYAN);
        rtbLog.setFont(new Font("Consolas", Font.PLAIN, 12));
        rtbLog.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(rtbLog);
        scrollLog.setPreferredSize(new Dimension(0, 300));
        scrollLog.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Log del Torneo Digital - Ordenamiento", 0, 0, new Font("SansSerif", Font.BOLD, 12), Color.DARK_GRAY));

        // Panel de Visualización (Centro)
        pnlVisualizacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        pnlVisualizacion.setBackground(Color.WHITE);
        pnlVisualizacion.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Visualización de Digimons", 0, 0, new Font("SansSerif", Font.BOLD, 14), Color.DARK_GRAY));

        contentPanel.add(lblCentral, BorderLayout.NORTH);
        contentPanel.add(pnlVisualizacion, BorderLayout.CENTER);
        contentPanel.add(scrollLog, BorderLayout.SOUTH);

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Eventos
        btnSalir.addActionListener(e -> {
            new FrmOpciones().setVisible(true);
            dispose();
        });

        btnBurbuja.addActionListener(e -> {
            rtbLog.setText("");
            pnlVisualizacion.removeAll();
            pnlVisualizacion.revalidate();
            pnlVisualizacion.repaint();
            int[] arr = logica.generarArregloDemo();
            new Thread(() -> logica.burbujaConLog(arr, rtbLog, pnlVisualizacion)).start();
        });

        btnSeleccion.addActionListener(e -> {
            rtbLog.setText("");
            pnlVisualizacion.removeAll();
            pnlVisualizacion.revalidate();
            pnlVisualizacion.repaint();
            int[] arr = logica.generarArregloDemo();
            new Thread(() -> logica.seleccionConLog(arr, rtbLog, pnlVisualizacion)).start();
        });

        btnInsercion.addActionListener(e -> {
            rtbLog.setText("");
            pnlVisualizacion.removeAll();
            pnlVisualizacion.revalidate();
            pnlVisualizacion.repaint();
            int[] arr = logica.generarArregloDemo();
            new Thread(() -> logica.insercionConLog(arr, rtbLog, pnlVisualizacion)).start();
        });

        btnQuicksort.addActionListener(e -> {
            rtbLog.setText("");
            pnlVisualizacion.removeAll();
            pnlVisualizacion.revalidate();
            pnlVisualizacion.repaint();
            int[] arr = logica.generarArregloDemo();
            new Thread(() -> logica.quicksortConLog(arr, 0, arr.length - 1, rtbLog, pnlVisualizacion)).start();
        });
    }

    private JButton crearBotonMenu(String texto) {
        JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(180, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(new Color(65, 105, 225));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        return btn;
    }
}
