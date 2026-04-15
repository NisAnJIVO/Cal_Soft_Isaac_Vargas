package com.marco.proyecto.examenvargastdd;

import java.util.List;

public class Calculadora {

    public static double calcularPromedio(List<Double> numeros) {
        // Caso especial: si la lista está vacía o es nula devolvemos 0
        if (numeros == null || numeros.isEmpty()) {
            return 0.0;
        }

        double sumaTotal = 0.0;

        // Sumamos todos los elementos de la lista
        for (Double n : numeros) {
            sumaTotal = sumaTotal + n;
        }

        // Calculamos el promedio
        double promedio = sumaTotal / numeros.size();
        
        return promedio;
    }
}