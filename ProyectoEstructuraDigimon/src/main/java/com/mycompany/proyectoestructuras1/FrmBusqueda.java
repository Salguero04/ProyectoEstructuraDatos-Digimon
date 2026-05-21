package com.mycompany.proyectoestructuras1;

import com.mycompany.proyectoestructuras1.logic.BusquedaLogic;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class FrmBusqueda extends JFrame {

    private BusquedaLogic logica;
    private JTextArea rtbLog;

    // Datos Demo
    private String[] nombresDigipedia = {"Agumon", "Angemon", "Gabumon", "Greymon", "Patamon", "WarGreymon"};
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

        // Lista gráfica de Digimons
        JPanel pnlDigimonList = new JPanel(new GridLayout(2, 3, 10, 10)); // 2 filas, 3 columnas
        pnlDigimonList.setBackground(Color.WHITE);
        
        for (int i = 0; i < nombresDigipedia.length; i++) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(new Color(240, 248, 255)); // Azul muy claro
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            
            JLabel lblImg = new JLabel();
            lblImg.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            // Intentar cargar la imagen
            String imgName = "/" + nombresDigipedia[i].toLowerCase() + ".png";
            java.net.URL imgUrl = getClass().getResource(imgName);
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } else {
                lblImg.setText("[?]");
                lblImg.setFont(new Font("SansSerif", Font.BOLD, 24));
                lblImg.setForeground(Color.GRAY);
            }
            
            JLabel lblNombre = new JLabel(nombresDigipedia[i], SwingConstants.CENTER);
            lblNombre.setFont(new Font("SansSerif", Font.BOLD, 16));
            lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
            lblNombre.setForeground(new Color(25, 25, 112)); // Midnight Blue
            
            JLabel lblPoder = new JLabel("Poder: " + poderesDigipedia[i], SwingConstants.CENTER);
            lblPoder.setFont(new Font("Consolas", Font.BOLD, 14));
            lblPoder.setForeground(new Color(139, 0, 0)); // Dark Red
            lblPoder.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            card.add(lblImg);
            card.add(Box.createVerticalStrut(10));
            card.add(lblNombre);
            card.add(lblPoder);
            
            pnlDigimonList.add(card);
        }
        
        JScrollPane scrollTable = new JScrollPane(pnlDigimonList);
        scrollTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Digimons Registrados (DigiPedia)", 0, 0, new Font("SansSerif", Font.BOLD, 14), Color.DARK_GRAY));
        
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
