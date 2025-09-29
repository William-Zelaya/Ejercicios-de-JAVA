/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5factorial;

import java.util.Scanner;

/**
 *
 * @author william
 */
public class Factorial {
   
    /**
     * Método estático para ejecutar la lógica del cálculo factorial.
     * @param scanner Objeto Scanner pasado desde la clase principal (Main).
     */
    public static void ejecutar(Scanner scanner) {
        int numero;

        System.out.println("\n--- EJERCICIO 5: CÁLCULO FACTORIAL ---");
        
        // Bucle para asegurar que la entrada sea un entero no negativo
        while (true) {
            System.out.print("Ingresa un número entero no negativo (n) para calcular su factorial (n!): ");
            
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                // Consumir el salto de línea pendiente después de nextInt()
                scanner.nextLine(); 
                
                if (numero >= 0) {
                    break; // Salir del bucle si el número es no negativo
                } else {
                    System.out.println("El número debe ser un entero no negativo (0 o mayor).");
                }
            } else {
                System.out.println("¡Error! Por favor, ingresa un número entero válido.");
                scanner.nextLine(); // Limpiar la entrada no válida
            }
        }
        
        // Llamar al método que calcula y muestra el factorial
        calcularYMostrarFactorial(numero);
    }
    
    // ------------------------------------------------------------------
    
    /**
     * Calcula y muestra el factorial del número dado.
     * Se usa 'long' para el resultado ya que el factorial crece muy rápido.
     * @param n El número entero no negativo para calcular el factorial.
     */
    public static void calcularYMostrarFactorial(int n) {
        
        // Caso base: 0! es igual a 1
        if (n == 0) {
            System.out.println("El factorial de " + n + "! es: 1");
            return; // Termina la ejecución del método
        }
        
        // Usamos 'long' para almacenar el resultado, ya que los factoriales crecen rápido.
        long factorial = 1;
        
        // La fórmula es: n! = n * (n-1) * (n-2) * ... * 1
        // Iteramos desde n hasta 1
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        
        System.out.println("Resultado: ");
        System.out.println("El factorial de " + n + "! es: " + factorial);
        
        // Nota: Si el número es muy grande (mayor a 20), el resultado excederá el límite de 'long'
        // y el valor será incorrecto (overflow).
    }
}
