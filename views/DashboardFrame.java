package views;

import models.Usuario;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {
    private Usuario usuario;
    
    public DashboardFrame(Usuario usuario) {
        this.usuario = usuario;
        inicializarComponentes();
        configurarVentana();
    }
    
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Encabezado
        JLabel lblBienvenida = new JLabel("¡Bienvenido al Sistema!", JLabel.CENTER);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 20));
        lblBienvenida.setForeground(new Color(0, 100, 200));
        
        JLabel lblUsuario = new JLabel("Usuario: " + usuario.getNombre() + 
                                     " (" + usuario.getUsername() + ")", JLabel.CENTER);
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Panel de información
        JPanel panelInfo = new JPanel(new GridLayout(3, 1, 10, 10));
        panelInfo.add(new JLabel("Has iniciado sesión correctamente", JLabel.CENTER));
        panelInfo.add(new JLabel("Este es el dashboard principal", JLabel.CENTER));
        
        // Botón de cerrar sesión
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(200, 0, 0));
        btnCerrarSesion.setForeground(Color.WHITE);
        
        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
        
        // Agregar componentes
        panelPrincipal.add(lblBienvenida, BorderLayout.NORTH);
        panelPrincipal.add(lblUsuario, BorderLayout.CENTER);
        
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.add(panelInfo, BorderLayout.CENTER);
        panelSur.add(btnCerrarSesion, BorderLayout.SOUTH);
        
        panelPrincipal.add(panelSur, BorderLayout.SOUTH);
        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    private void configurarVentana() {
        setTitle("Dashboard - Sistema de Login");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    private void cerrarSesion() {
        int respuesta = JOptionPane.showConfirmDialog(this,
            "¿Estás seguro de que quieres cerrar sesión?",
            "Cerrar Sesión",
            JOptionPane.YES_NO_OPTION);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            // Volver al login
            loginFrame login = new loginFrame();
            login.setVisible(true);
            this.dispose();
        }
    }
}