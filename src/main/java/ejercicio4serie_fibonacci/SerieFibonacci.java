/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4serie_fibonacci;

import java.util.Scanner;

/**
 *
 * @author william
 */
public class SerieFibonacci {
    
    /**
 * Clase que implementa la lógica para mostrar los n primeros términos
 * de la Serie de Fibonacci, recibiendo el Scanner de la clase principal.
 */


    /**
     * Método estático para ejecutar la lógica de la Serie de Fibonacci.
     * @param scanner Objeto Scanner pasado desde la clase principal (Main).
     */
    public static void ejecutar(Scanner scanner) {
        int n;

        System.out.println("\n--- EJERCICIO 4: SERIE FIBONACCI ---");
        
        // Bucle para asegurar que la entrada sea un entero positivo
        while (true) {
            System.out.print("Ingresa el número de términos (n) de la serie Fibonacci que deseas ver: ");
            
            // Verificamos si la siguiente entrada es un entero
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                // Consumir el salto de línea pendiente después de nextInt()
                scanner.nextLine(); 
                
                if (n > 0) {
                    break; // Salir del bucle si n es un entero positivo
                } else {
                    System.out.println("El número de términos debe ser un entero positivo.");
                }
            } else {
                System.out.println("¡Error! Por favor, ingresa un número entero válido.");
                scanner.nextLine(); // Limpiar la entrada no válida
            }
        }
        
        // Llamar al método que genera y muestra la serie
        mostrarSerieFibonacci(n);
    }
    
    // ------------------------------------------------------------------
    
    /**
     * Genera y muestra los primeros n términos de la serie de Fibonacci.
     * Se usa 'long' para manejar valores grandes de la serie.
     * @param n El número de términos a generar.
     */
    public static void mostrarSerieFibonacci(int n) {
        
        // Inicializamos los dos primeros términos. Usamos 'long' para soportar números grandes.
        long a = 0; // f(0)
        long b = 1; // f(1)
        
        System.out.println("Resultado: ");
        
        if (n == 1) {
            System.out.print(a);
        } else if (n >= 2) {
            // Imprimir los dos primeros términos
            System.out.print(a + ", " + b);
            
            // Bucle para generar los términos restantes (desde la posición 2)
            for (int i = 2; i < n; i++) {
                // c es el nuevo término: la suma de los dos anteriores
                long c = a + b;
                
                // Imprimir el nuevo término
                System.out.print(", " + c);
                
                // Desplazamiento: Actualizar a y b para la siguiente iteración
                a = b;
                b = c;
            }
        }
        
        System.out.println(); // Salto de línea para la limpieza de la consola
    }
}

