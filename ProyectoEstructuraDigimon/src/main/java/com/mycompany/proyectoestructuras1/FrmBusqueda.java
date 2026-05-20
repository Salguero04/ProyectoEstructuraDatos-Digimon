package com.mycompany.proyectoestructuras1;

import com.mycompany.proyectoestructuras1.logic.BusquedaLogic;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class FrmBusqueda extends JFrame {

    private BusquedaLogic logica;
    private JTextArea rtbLog;

    // Datos Demo
    private String[] nombresDigipedia = {"Agumon", "Angewomon", "Gabumon", "Greymon", "Patamon", "WarGreymon"};
    private int[] poderesDigipedia = {320, 380, 450, 1500, 7200, 9800}; // Debe estar ordenado para Binaria

    public FrmBusqueda() {
        logica = new BusquedaLogic();

        setTitle("PROYECTO DE ESTRUCTURA DE DATOS - BÚSQUEDA");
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

        JButton btnBinaria = crearBotonMenu("Búsqueda Binaria");
        JButton btnSecuencial = crearBotonMenu("Búsqueda Secuencial");
        JButton btnSalir = crearBotonMenu("Salir");

        menuPanel.add(btnBinaria);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnSecuencial);
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnSalir);

        // Panel Central
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel lblCentral = new JLabel("La DigiPedia", SwingConstants.CENTER);
        lblCentral.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblCentral.setForeground(new Color(0, 102, 204));
        lblCentral.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Tabla con los datos disponibles para buscar
        String[] columnNames = {"Digimon", "Nivel de Poder"};
        Object[][] data = new Object[nombresDigipedia.length][2];
        for (int i = 0; i < nombresDigipedia.length; i++) {
            data[i][0] = nombresDigipedia[i];
            data[i][1] = poderesDigipedia[i];
        }
        JTable table = new JTable(data, columnNames);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(220, 230, 245));
        table.setEnabled(false); // Solo lectura
        JScrollPane scrollTable = new JScrollPane(table);
        scrollTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Digimons Registrados", 0, 0, new Font("SansSerif", Font.BOLD, 12), Color.DARK_GRAY));
        
        // Console Log Panel (Abajo)
        rtbLog = new JTextArea();
        rtbLog.setBackground(new Color(20, 20, 40));
        rtbLog.setForeground(Color.CYAN);
        rtbLog.setFont(new Font("Consolas", Font.PLAIN, 12));
        rtbLog.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(rtbLog);
        scrollLog.setPreferredSize(new Dimension(0, 300));
        scrollLog.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Log DigiPedia - Sistema de Búsqueda", 0, 0, new Font("SansSerif", Font.BOLD, 12), Color.DARK_GRAY));

        contentPanel.add(lblCentral, BorderLayout.NORTH);
        contentPanel.add(scrollTable, BorderLayout.CENTER);
        contentPanel.add(scrollLog, BorderLayout.SOUTH);

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Eventos
        btnSalir.addActionListener(e -> {
            new FrmOpciones().setVisible(true);
            dispose();
        });

        btnSecuencial.addActionListener(e -> {
            try {
                String busqueda = JOptionPane.showInputDialog(this, "Digimon a buscar (Ej. Patamon):");
                if (busqueda != null && !busqueda.trim().isEmpty()) {
                    rtbLog.setText("");
                    logica.busquedaSecuencialConLog(nombresDigipedia, busqueda, rtbLog);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBinaria.addActionListener(e -> {
            try {
                String poderStr = JOptionPane.showInputDialog(this, "Nivel de poder a buscar (Ej. 7200):");
                if (poderStr != null) {
                    int poder = Integer.parseInt(poderStr);
                    rtbLog.setText("");
                    logica.busquedaBinariaConLog(poderesDigipedia, poder, rtbLog);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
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
