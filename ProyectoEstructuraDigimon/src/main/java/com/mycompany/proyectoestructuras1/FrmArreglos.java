package com.mycompany.proyectoestructuras1;

import com.mycompany.proyectoestructuras1.logic.ArreglosLogic;
import com.mycompany.proyectoestructuras1.models.Digimon;

import javax.swing.*;
import java.awt.*;

public class FrmArreglos extends JFrame {

    private ArreglosLogic logica;
    private JTextArea rtbLog;

    public FrmArreglos() {
        logica = new ArreglosLogic();

        setTitle("PROYECTO DE ESTRUCTURA DE DATOS - ARREGLOS (DigiArchivo)");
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

        JButton btnInsertar = crearBotonMenu("Insertar");
        JButton btnEliminar = crearBotonMenu("Eliminar");
        JButton btnModificar = crearBotonMenu("Modificar");
        JButton btnBuscar = crearBotonMenu("Buscar");
        JButton btnSalir = crearBotonMenu("Salir");

        menuPanel.add(btnInsertar);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnEliminar);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnModificar);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnBuscar);
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnSalir);

        // Panel Central
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        JLabel lblCentral = new JLabel("Gestión del DigiArchivo", SwingConstants.CENTER);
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
        scrollLog.setPreferredSize(new Dimension(0, 200));
        scrollLog.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Log del Sistema - DigiArchivo", 0, 0, new Font("SansSerif", Font.BOLD, 12), Color.DARK_GRAY));

        contentPanel.add(lblCentral, BorderLayout.NORTH);
        contentPanel.add(scrollLog, BorderLayout.SOUTH);

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Eventos
        btnSalir.addActionListener(e -> {
            new FrmOpciones().setVisible(true);
            dispose();
        });

        btnInsertar.addActionListener(e -> {
            try {
                String nombre = JOptionPane.showInputDialog(this, "Nombre del Digimon:");
                if (nombre != null && !nombre.trim().isEmpty()) {
                    String nivelStr = JOptionPane.showInputDialog(this, "Nivel (1-100):");
                    int nivel = Integer.parseInt(nivelStr);
                    Digimon d = new Digimon(1, nombre, "Vacuna", nivel, "Ataque Base");
                    logica.insertar(d, rtbLog);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnEliminar.addActionListener(e -> {
            try {
                String posStr = JOptionPane.showInputDialog(this, "Posición a eliminar (0-5):");
                if (posStr != null) {
                    logica.eliminar(Integer.parseInt(posStr), rtbLog);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnModificar.addActionListener(e -> {
            try {
                String posStr = JOptionPane.showInputDialog(this, "Posición a modificar (0-5):");
                if (posStr != null) {
                    String nombre = JOptionPane.showInputDialog(this, "Nuevo Nombre:");
                    Digimon d = new Digimon(1, nombre, "Vacuna", 50, "Ataque Base");
                    logica.modificar(Integer.parseInt(posStr), d, rtbLog);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBuscar.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(this, "Nombre a buscar:");
            if (nombre != null && !nombre.trim().isEmpty()) {
                int pos = logica.buscar(nombre, rtbLog);
                if (pos != -1) {
                    JOptionPane.showMessageDialog(this, "Digimon encontrado en posición " + pos);
                }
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
