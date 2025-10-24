package views;

import views.loginFrame; 
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear y mostrar la ventana de login en el hilo de EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Se asume que loginFrame existe en el paquete views.loginFrame
                loginFrame frame = new loginFrame();
                
               
                frame.setVisible(true); 
            }
        });
    }
}
