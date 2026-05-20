package com.mycompany.proyectoestructuras1;

public class Main {
    public static void main(String[] args) {
        // Configurar el Look and Feel para que se vea moderno
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        // Iniciar la aplicación mostrando el FrmLogin
        // NOTA: Descomenta las líneas de abajo una vez que hayas creado FrmLogin en NetBeans
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmLogin().setVisible(true);
            }
        });

        
        System.out.println("Proyecto estructurado correctamente. Falta crear FrmLogin en NetBeans.");
    }
}
