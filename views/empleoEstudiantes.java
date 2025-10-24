package views;

import utils.Validaciones;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class loginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegistro;

    public loginFrame() {
        initComponents();
        setupFrame();
    }

    private void initComponents() {
        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("PLATAFORMA EMPLEO ESTUDIANTES", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(lblTitulo, gbc);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        mainPanel.add(lblEmail, gbc);

        txtEmail = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(txtEmail, gbc);

        // Contraseña
        JLabel lblPassword = new JLabel("Contraseña:");
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(txtPassword, gbc);

        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnLogin = new JButton("Iniciar Sesión");
        btnRegistro = new JButton("Registrarse");

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegistro);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);

        // Agregar listeners
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        btnRegistro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrar();
            }
        });

        add(mainPanel);
    }

    private void setupFrame() {
        setTitle("Plataforma de Empleo - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);
    }

    private void login() {
        String email = txtEmail.getText();
        String password = new String(txtPassword.getPassword());

        // Validar campos
        if (!Validaciones.validarEmail(email)) {
            JOptionPane.showMessageDialog(this,
                Validaciones.obtenerMensajeError("email", email),
                "Error de Validación",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!Validaciones.validarPassword(password)) {
            JOptionPane.showMessageDialog(this,
                Validaciones.obtenerMensajeError("password", password),
                "Error de Validación",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Simular login exitoso
        JOptionPane.showMessageDialog(this,
            "Login exitoso! Redirigiendo al dashboard...",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);

        // Abrir dashboard
        abrirDashboard();
    }

    private void registrar() {
        JOptionPane.showMessageDialog(this,
            "Funcionalidad de registro en desarrollo...",
            "Registro",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void abrirDashboard() {
        DashboardFrame dashboard = new DashboardFrame();
        dashboard.setVisible(true);
        this.dispose(); // Cerrar ventana de login
    }
}