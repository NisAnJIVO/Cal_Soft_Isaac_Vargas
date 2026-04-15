package com.marco.proyecto.examenvargastdd;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CalculadoraTest {

    @Test
    public void testCalcularPromedio() {
        // Caso 1
        List<Double> lista1 = Arrays.asList(10.0, 20.0, 30.0, 40.0);
        assertEquals(25.0, Calculadora.calcularPromedio(lista1), 0.01);

        // Caso 2
        List<Double> lista2 = Arrays.asList(-10.0, -20.0, -30.0);
        assertEquals(-20.0, Calculadora.calcularPromedio(lista2), 0.01);

        // Caso 4
        List<Double> lista4 = Arrays.asList(100.0);
        assertEquals(100.0, Calculadora.calcularPromedio(lista4), 0.01);

        // Caso 5
        List<Double> lista5 = Collections.emptyList();
        assertEquals(0.0, Calculadora.calcularPromedio(lista5), 0.01);
    }
}