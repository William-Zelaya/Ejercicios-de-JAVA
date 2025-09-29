/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio7adivinar_numero;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author william
 */
public class AdivinarNumero {
    
    /**
     * Método estático para ejecutar la lógica del juego.
     * @param scanner Objeto Scanner pasado desde la clase principal (Main).
     */
    public static void ejecutar(Scanner scanner) {
        
        System.out.println("\n--- EJERCICIO 7: ADIVINAR EL NÚMERO ---");
        System.out.println("¡Adivina el número secreto entre 1 y 100!");
        
        // 1. Generar el número secreto
        // new Random().nextInt(100) genera un número entre 0 y 99.
        // Al sumar 1, el rango se convierte en 1 a 100.
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        
        int intentoUsuario;
        int contadorIntentos = 0;
        boolean adivinado = false;
        
        // 2. Bucle principal del juego
        while (!adivinado) {
            
            System.out.print("Ingresa tu intento: ");
            
            // 3. Validar la entrada del usuario
            if (scanner.hasNextInt()) {
                intentoUsuario = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea
                contadorIntentos++; // Contar este intento

                // 4. Comprobar la suposición del usuario
                if (intentoUsuario == numeroSecreto) {
                    adivinado = true; // El bucle terminará
                    System.out.println("¡Felicidades! Lo lograste en " + contadorIntentos + " intentos.");
                } else if (intentoUsuario > numeroSecreto) {
                    System.out.println("Demasiado alto. Intenta de nuevo.");
                } else { // intentoUsuario < numeroSecreto
                    System.out.println("Demasiado bajo. Intenta de nuevo.");
                }
            } else {
                // Si la entrada no es un entero
                System.out.println("Entrada no válida. Por favor, ingresa un número entero.");
                scanner.nextLine(); // Limpiar la entrada no válida
            }
        }
        
        System.out.println("------------------------------------------");
    }
}
