package com.mycompany.proyectoestructuras1;

import com.mycompany.proyectoestructuras1.logic.RecursividadLogic;

import javax.swing.*;
import java.awt.*;

public class FrmRecursividad extends JFrame {

    private RecursividadLogic logica;
    private JTextArea rtbLog;

    public FrmRecursividad() {
        logica = new RecursividadLogic();

        setTitle("PROYECTO DE ESTRUCTURA DE DATOS - RECURSIVIDAD");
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

        JButton btnFactorial = crearBotonMenu("Factorial");
        JButton btnFibonacci = crearBotonMenu("Fibonacci");
        JButton btnSalir = crearBotonMenu("Salir");

        menuPanel.add(btnFactorial);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnFibonacci);
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnSalir);

        // Panel Central
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        JLabel lblCentral = new JLabel("La Evolución Digital", SwingConstants.CENTER);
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
        scrollLog.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Log Recursivo - DigiCore Energy System", 0, 0, new Font("SansSerif", Font.BOLD, 12), Color.DARK_GRAY));

        contentPanel.add(lblCentral, BorderLayout.NORTH);
        contentPanel.add(scrollLog, BorderLayout.SOUTH);

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Eventos
        btnSalir.addActionListener(e -> {
            new FrmOpciones().setVisible(true);
            dispose();
        });

        btnFactorial.addActionListener(e -> {
            try {
                String nStr = JOptionPane.showInputDialog(this, "Calcular Factorial de N:");
                if (nStr != null) {
                    rtbLog.setText(""); // limpiar
                    int n = Integer.parseInt(nStr);
                    rtbLog.append("[ENTRADA] Calculando Factorial(" + n + ")\n");
                    long res = logica.factorialConLog(n, 1, rtbLog);
                    rtbLog.append("[RESULTADO] Factorial(" + n + ") = " + res + " ✓\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnFibonacci.addActionListener(e -> {
            try {
                String nStr = JOptionPane.showInputDialog(this, "Calcular Fibonacci posición N:");
                if (nStr != null) {
                    rtbLog.setText(""); // limpiar
                    int n = Integer.parseInt(nStr);
                    rtbLog.append("[ENTRADA] Calculando Fibonacci(" + n + ")\n");
                    long res = logica.fibonacciConLog(n, 1, rtbLog);
                    rtbLog.append("[RESULTADO] Fibonacci(" + n + ") = " + res + " ✓\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
