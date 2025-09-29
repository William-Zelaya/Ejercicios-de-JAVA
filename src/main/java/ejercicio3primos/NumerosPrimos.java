/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3primos;

import java.util.Scanner;

/**
 *
 * @author william
 */
public class NumerosPrimos {
    public static void ejecutar(Scanner entrada) {
        String opcion;

        do {
            System.out.println("\n====================================");
            System.out.println("      Números Primos");
            System.out.println("====================================");
            System.out.print("Ingrese un número entero positivo: ");
            
            // Usamos un try-catch por si el usuario no ingresa un número válido
            try {
                int numero = entrada.nextInt();
                entrada.nextLine(); // Limpiamos el buffer

                // Llamamos a un método que hace la lógica principal
                if (esNumeroPrimo(numero)) {
                    System.out.printf("-> El número %d SÍ es primo.%n", numero);
                } else {
                    System.out.printf("-> El número %d NO es primo.%n", numero);
                }

            } catch (Exception e) {
                System.out.println("Error: Por favor, ingrese un número entero válido.");
                entrada.nextLine(); // Limpiamos el buffer en caso de error
            }

            System.out.print("\n¿Desea verificar otro número? (s/n): ");
            opcion = entrada.nextLine();

        } while (opcion.equalsIgnoreCase("s"));

        System.out.println("Regresando al menú principal...");
    }

    /**
     * Función que determina si un número es primo.
     * @param numero El número a verificar.
     * @return true si es primo, false si no lo es.
     */
    public static boolean esNumeroPrimo(int numero) {
        // Por definición, los números menores o iguales a 1 no son primos.
        if (numero <= 1) {
            return false;
        }

        // El bucle busca divisores. Si encuentra uno, el número no es primo.
        // Solo es necesario buscar hasta la raíz cuadrada del número por eficiencia.
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            // Si el número es divisible por 'i', entonces 'i' es un divisor.
            if (numero % i == 0) {
                return false; // No es primo.
            }
        }

        // Si el bucle termina sin encontrar divisores, el número es primo.
        return true;
    }
}
