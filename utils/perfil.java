package utils;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class perfil {
    
    // Validaciones para email
    public static boolean validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
    }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email.trim());
        
        return matcher.matches();
    }
    
    // Validaciones para contraseña
    public static boolean validarPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        // Debe contener al menos una mayúscula, una minúscula, un número
        boolean tieneMayuscula = Pattern.compile("[A-Z]").matcher(password).find();
        boolean tieneMinuscula = Pattern.compile("[a-z]").matcher(password).find();
        boolean tieneNumero = Pattern.compile("[0-9]").matcher(password).find();
        
        return tieneMayuscula && tieneMinuscula && tieneNumero;
    }
    
    // Método para obtener mensajes de error
    public static String obtenerMensajeError(String campo, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return "El campo " + campo + " no puede estar vacío";
        }
        
        switch (campo.toLowerCase()) {
            case "email":
                if (!validarEmail(valor)) return "Formato de email inválido";
                break;
            case "password":
                if (!validarPassword(valor)) 
                    return "La contraseña debe tener al menos 8 caracteres, una mayúscula, una minúscula y un número";
                break;
        }
        
        return null;
    }
}