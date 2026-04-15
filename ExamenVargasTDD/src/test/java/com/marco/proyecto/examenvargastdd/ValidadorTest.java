package com.marco.proyecto.examenvargastdd;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ValidadorTest {

    @Test
    public void testValidarContrasena() {
        // Caso 1
        assertTrue(Validador.esSegura("Password11"), "Debería ser segura");
        
        // Caso 2
        assertFalse(Validador.esSegura("password11"), "Falla por falta de mayúscula");
        
        // Caso 3
        assertFalse(Validador.esSegura("Password"), "Falla por falta de número");
        
        // Caso 4
        assertFalse(Validador.esSegura("Pas1"), "Falla por ser muy corta");
        
        // Caso 5
        assertFalse(Validador.esSegura(""), "Falla por estar vacía");
    }
}