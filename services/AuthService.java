package services;

import models.Usuario;
import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<Usuario> usuarios;
    
    public AuthService() {
        usuarios = new ArrayList<>();
        // Usuarios de ejemplo
        usuarios.add(new Usuario("admin", "1234", "Administrador"));
        usuarios.add(new Usuario("usuario1", "password1", "Juan Pérez"));
        usuarios.add(new Usuario("estudiante", "java2024", "María García"));
    }
    
    public Usuario autenticar(String username, String password) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(username) && 
                usuario.getPassword().equals(password)) {
                return usuario;
            }
        }
        return null; // Si no encuentra el usuario
    }
    
    public boolean agregarUsuario(Usuario nuevoUsuario) {
        // Verificar si el username ya existe
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(nuevoUsuario.getUsername())) {
                return false;
            }
        }
        usuarios.add(nuevoUsuario);
        return true;
    }
    
    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios); // Retorna copia de la lista
    }
}