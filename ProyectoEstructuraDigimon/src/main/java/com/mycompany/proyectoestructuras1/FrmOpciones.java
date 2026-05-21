package com.mycompany.proyectoestructuras1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class FrmOpciones extends JFrame {

    public FrmOpciones() {
        setTitle("PROYECTO DE ESTRUCTURA DE DATOS - OPCIONES");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Lateral Izquierdo (Menú)
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(220, 230, 245));
        menuPanel.setPreferredSize(new Dimension(200, 0));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton btnArreglos = crearBotonMenu("Arreglos");
        JButton btnRecursividad = crearBotonMenu("Recursividad");
        JButton btnOrdenamiento = crearBotonMenu("Ordenamiento");
        JButton btnBusqueda = crearBotonMenu("Búsqueda");
        JButton btnSalir = crearBotonMenu("Salir");

        menuPanel.add(btnArreglos);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnRecursividad);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnOrdenamiento);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(btnBusqueda);
        menuPanel.add(Box.createVerticalGlue()); // Empuja salir abajo
        menuPanel.add(btnSalir);

        // Panel Central (Contenido)
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 20, 10);
        
        try {
            java.net.URL imgUrl = getClass().getResource("/logo-vertical.png");
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage();
                Image newimg = img.getScaledInstance(250, -1, java.awt.Image.SCALE_SMOOTH);
                icon = new ImageIcon(newimg);
                JLabel lblLogo = new JLabel(icon);
                contentPanel.add(lblLogo, gbc);
            }
        } catch (Exception e) {}

        gbc.gridy = 1;
        JLabel lblCentral = new JLabel("UNIVERSIDAD DE GUAYAQUIL - DigiWorld Hub");
        lblCentral.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblCentral.setForeground(new Color(0, 102, 204));
        contentPanel.add(lblCentral, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(5, 10, 5, 10);
        JLabel lblInt1 = new JLabel("> Chalen Gordillo Adrián Arturo");
        lblInt1.setFont(new Font("SansSerif", Font.PLAIN, 18));
        contentPanel.add(lblInt1, gbc);

        gbc.gridy = 3;
        JLabel lblInt2 = new JLabel("> Gómez Bermeo Carlos Luis");
        lblInt2.setFont(new Font("SansSerif", Font.PLAIN, 18));
        contentPanel.add(lblInt2, gbc);

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Eventos
        btnSalir.addActionListener((ActionEvent e) -> {
            new FrmLogin().setVisible(true);
            dispose();
        });

        btnArreglos.addActionListener(e -> {
            new FrmArreglos().setVisible(true);
            dispose();
        });
        
        btnRecursividad.addActionListener(e -> {
            new FrmRecursividad().setVisible(true);
            dispose();
        });
        
        btnOrdenamiento.addActionListener(e -> {
            new FrmOrdenamiento().setVisible(true);
            dispose();
        });
        
        btnBusqueda.addActionListener(e -> {
            new FrmBusqueda().setVisible(true);
            dispose();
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
