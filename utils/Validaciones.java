package utils;

public class Validaciones {
    
    public static boolean validarUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        // El username debe tener al menos 3 caracteres
        return username.length() >= 3;
    }
    
    public static boolean validarPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        // La contraseña debe tener al menos 4 caracteres
        return password.length() >= 4;
    }
    
    public static boolean contieneSoloLetrasYNumeros(String texto) {
        return texto != null && texto.matches("^[a-zA-Z0-9]+$");
    }
}
