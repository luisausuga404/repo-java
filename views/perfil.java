package views;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private JTabbedPane tabbedPane;

    public DashboardFrame() {
        initComponents();
        setupFrame();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();

        // Pestaña de Perfil
        JPanel perfilPanel = crearPanelPerfil();
        tabbedPane.addTab("Mi Perfil", perfilPanel);

        // Pestaña de Búsqueda
        JPanel busquedaPanel = crearPanelBusqueda();
        tabbedPane.addTab("Buscar Ofertas", busquedaPanel);

        // Pestaña de Chat
        JPanel chatPanel = crearPanelChat();
        tabbedPane.addTab("Chat", chatPanel);

        add(tabbedPane);
    }

    private JPanel crearPanelPerfil() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Nombre:"));
        panel.add(new JTextField());

        panel.add(new JLabel("Email:"));
        panel.add(new JTextField());

        panel.add(new JLabel("Área de Estudio:"));
        panel.add(new JTextField());

        panel.add(new JLabel("Ubicación:"));
        panel.add(new JTextField());

        JButton btnGuardar = new JButton("Guardar Perfil");
        panel.add(btnGuardar);

        return panel;
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel filtrosPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        filtrosPanel.add(new JLabel("Área:"));
        filtrosPanel.add(new JTextField());
        filtrosPanel.add(new JLabel("Ubicación:"));
        filtrosPanel.add(new JTextField());
        filtrosPanel.add(new JLabel("Tipo:"));
        filtrosPanel.add(new JComboBox<>(new String[]{"Empleo", "Estudio"}));

        JButton btnBuscar = new JButton("Buscar");
        filtrosPanel.add(btnBuscar);

        panel.add(filtrosPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JList<>()), BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelChat() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JList<String> listaContactos = new JList<>(new String[]{
            "Juan Pérez - Mentor",
            "María García - Estudiante",
            "Carlos López - Empresa"
        });
        
        JTextArea areaMensajes = new JTextArea();
        areaMensajes.setEditable(false);
        
        JTextField campoMensaje = new JTextField();
        JButton btnEnviar = new JButton("Enviar");

        panel.add(new JScrollPane(listaContactos), BorderLayout.WEST);
        panel.add(new JScrollPane(areaMensajes), BorderLayout.CENTER);
        
        JPanel panelEnvio = new JPanel(new BorderLayout());
        panelEnvio.add(campoMensaje, BorderLayout.CENTER);
        panelEnvio.add(btnEnviar, BorderLayout.EAST);
        
        panel.add(panelEnvio, BorderLayout.SOUTH);

        return panel;
    }

    private void setupFrame() {
        setTitle("Plataforma de Empleo - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
}
