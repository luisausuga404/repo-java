package views;

import models.Usuario;
import services.AuthService;
import utils.Validaciones;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class loginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnLimpiar;
    private AuthService authService;
    
    public loginFrame() {
        authService = new AuthService();
        inicializarComponentes();
        configurarVentana();
    }
    
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel principal con márgenes
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel lblTitulo = new JLabel("Sistema de Login", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(0, 100, 200));
        
        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));
        
        JLabel lblUsername = new JLabel("Usuario:");
        txtUsername = new JTextField();
        
        JLabel lblPassword = new JLabel("Contraseña:");
        txtPassword = new JPasswordField();
        
        panelFormulario.add(lblUsername);
        panelFormulario.add(txtUsername);
        panelFormulario.add(lblPassword);
        panelFormulario.add(txtPassword);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnLogin = new JButton("Iniciar Sesión");
        btnLimpiar = new JButton("Limpiar");
        
        // Estilos de botones
        btnLogin.setBackground(new Color(0, 150, 0));
        btnLogin.setForeground(Color.WHITE);
        btnLimpiar.setBackground(new Color(200, 0, 0));
        btnLimpiar.setForeground(Color.WHITE);
        
        panelBotones.add(btnLogin);
        panelBotones.add(btnLimpiar);
        
        // Agregar componentes al panel principal
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        
        add(panelPrincipal, BorderLayout.CENTER);
        
        // Agregar action listeners
        agregarEventListeners();
    }
    
    private void configurarVentana() {
        setTitle("Sistema de Login - Desarrollo de Software");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);
    }
    
    private void agregarEventListeners() {
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
        
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });
        
        // Enter en password también ejecuta login
        txtPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
    }
    
    private void realizarLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        // Validaciones
        if (!Validaciones.validarUsername(username)) {
            JOptionPane.showMessageDialog(this, 
                "El usuario debe tener al menos 3 caracteres", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!Validaciones.validarPassword(password)) {
            JOptionPane.showMessageDialog(this, 
                "La contraseña debe tener al menos 4 caracteres", 
                "Error de Validación", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Intentar autenticar
        Usuario usuarioAutenticado = authService.autenticar(username, password);
        
        if (usuarioAutenticado != null) {
            JOptionPane.showMessageDialog(this, 
                "¡Bienvenido, " + usuarioAutenticado.getNombre() + "!", 
                "Login Exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Abrir dashboard
            abrirDashboard(usuarioAutenticado);
            
        } else {
            JOptionPane.showMessageDialog(this, 
                "Usuario o contraseña incorrectos", 
                "Error de Autenticación", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void abrirDashboard(Usuario usuario) {
        DashboardFrame dashboard = new DashboardFrame(usuario);
    dashboard.setVisible(true);
        this.dispose(); // Cerrar ventana de login
    }
    
    private void limpiarCampos() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtUsername.requestFocus(); // Poner foco en username
    }
}