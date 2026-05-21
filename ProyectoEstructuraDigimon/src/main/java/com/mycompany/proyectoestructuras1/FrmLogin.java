package com.mycompany.proyectoestructuras1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JTextField txtEmpresa;
    private JButton btnIngresar;
    private JButton btnSalir;

    public FrmLogin() {
        setTitle("Portal Digital - Login");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);

        // Panel Principal con color de fondo
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(65, 105, 225)); // Azul
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Títulos
        JLabel lblTitulo1 = crearLabelBlanco("BIENVENIDOS AL SISTEMA", 20, Font.BOLD);
        JLabel lblTitulo2 = crearLabelBlanco("Proyecto de estructura de Datos", 14, Font.PLAIN);
        JLabel lblTitulo3 = crearLabelBlanco("CURSO SOFT NO 3-3", 14, Font.PLAIN);
        JLabel lblTitulo4 = crearLabelBlanco("GRUPO #2", 14, Font.PLAIN);

        // Panel de Formulario
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 15));
        formPanel.setBackground(new Color(65, 105, 225));
        formPanel.setMaximumSize(new Dimension(300, 100));

        formPanel.add(crearLabelBlanco("Usuario:", 14, Font.BOLD));
        txtUsuario = new JTextField();
        formPanel.add(txtUsuario);

        formPanel.add(crearLabelBlanco("Password:", 14, Font.BOLD));
        txtPassword = new JPasswordField();
        formPanel.add(txtPassword);

        formPanel.add(crearLabelBlanco("Empresa:", 14, Font.BOLD));
        txtEmpresa = new JTextField();
        formPanel.add(txtEmpresa);

        // Botones
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(new Color(65, 105, 225));
        
        btnIngresar = new JButton("Ingresar");
        btnSalir = new JButton("Salir");
        btnPanel.add(btnIngresar);
        btnPanel.add(btnSalir);

        // Agregar componentes al panel principal con espacios
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(lblTitulo1);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(lblTitulo2);
        mainPanel.add(lblTitulo3);
        mainPanel.add(lblTitulo4);
        
        mainPanel.add(Box.createVerticalStrut(20));
        
        try {
            java.net.URL imgUrl = getClass().getResource("/logo-vertical.png");
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage();
                // Escalar a un tamaño adecuado para el login
                Image newimg = img.getScaledInstance(120, -1, java.awt.Image.SCALE_SMOOTH);
                icon = new ImageIcon(newimg);
                JLabel lblLogo = new JLabel(icon);
                lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
                mainPanel.add(lblLogo);
            } else {
                mainPanel.add(crearLabelBlanco("(Logo no encontrado)", 16, Font.ITALIC));
            }
        } catch (Exception e) {
            mainPanel.add(crearLabelBlanco("(Error cargando Logo)", 16, Font.ITALIC));
        }

        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(btnPanel);

        add(mainPanel);

        // Eventos
        btnSalir.addActionListener(e -> System.exit(0));

        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Validar credenciales base del plan
                String user = txtUsuario.getText();
                String pass = new String(txtPassword.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(FrmLogin.this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                } else if ((user.equals("agumon") && pass.equals("digi123")) || 
                           (user.equals("gabumon") && pass.equals("digi456"))) {
                    // Acceso correcto
                    FrmOpciones opciones = new FrmOpciones();
                    opciones.setVisible(true);
                    dispose(); // Cierra el login
                } else {
                    JOptionPane.showMessageDialog(FrmLogin.this, "Credenciales incorrectas", "Acceso Denegado", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    private JLabel crearLabelBlanco(String texto, int size, int style) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", style, size));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
}
