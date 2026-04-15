package com.marco.proyecto.examenvargastdd;

public class Validador {

    public static boolean esSegura(String password) {
        // Primero verificamos que no sea nula y que tenga el largo mínimo
        if (password == null) {
            return false;
        }
        
        if (password.length() < 8) {
            return false;
        }

        // Variables para saber si encontramos lo que buscamos
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;

        // Recorremos cada letra de la contraseña
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            // Verificamos si es mayúscula
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
            // Verificamos si es un número
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        // Solo si tiene ambas cosas devolvemos true
        if (tieneMayuscula == true && tieneNumero == true) {
            return true;
        } else {
            return false;
        }
    }
}