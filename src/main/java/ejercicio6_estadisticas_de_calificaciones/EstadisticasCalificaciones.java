/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6_estadisticas_de_calificaciones;

import java.util.Scanner;

/**
 *
 * @author william
 */
public class EstadisticasCalificaciones {
    
    /**
     * Método estático para ejecutar la lógica de las estadísticas de calificaciones.
     * @param scanner Objeto Scanner pasado desde la clase principal (Main).
     */
    public static void ejecutar(Scanner scanner) {
        int nEstudiantes;

        System.out.println("\n--- EJERCICIO 6: ESTADÍSTICAS DE CALIFICACIONES ---");
        
        // 1. Obtener el número de estudiantes (N)
        while (true) {
            System.out.print("Ingresa el número total de estudiantes (N): ");
            
            if (scanner.hasNextInt()) {
                nEstudiantes = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea
                
                if (nEstudiantes > 0) {
                    break;
                } else {
                    System.out.println("El número de estudiantes debe ser positivo.");
                }
            } else {
                System.out.println("¡Error! Por favor, ingresa un número entero válido.");
                scanner.nextLine(); // Limpiar la entrada no válida
            }
        }
        
        // 2. Realizar el cálculo de las estadísticas
        calcularEstadisticas(scanner, nEstudiantes);
    }
    
    // ------------------------------------------------------------------
    
    /**
     * Pide las calificaciones y calcula el promedio, la nota más alta y la más baja.
     * @param scanner El objeto Scanner para la lectura de datos.
     * @param n El número de calificaciones a procesar.
     */
    public static void calcularEstadisticas(Scanner scanner, int n) {
        
        // Inicializar variables
        double sumaNotas = 0.0;
        // Inicializamos max y min con valores que serán inmediatamente reemplazados 
        // por la primera nota válida. Usamos Double.MIN_VALUE y Double.MAX_VALUE por seguridad.
        double notaMasAlta = Double.MIN_VALUE; 
        double notaMasBaja = Double.MAX_VALUE;
        double notaActual;

        System.out.println("Ingresa las calificaciones (pueden tener decimales):");
        
        // Bucle para pedir la nota de cada uno de los N estudiantes
        for (int i = 1; i <= n; i++) {
            while (true) {
                System.out.print("Nota del estudiante " + i + ": ");
                
                if (scanner.hasNextDouble()) {
                    notaActual = scanner.nextDouble();
                    scanner.nextLine(); // Consumir el salto de línea
                    
                    // Opcional: Podrías validar que la nota esté en un rango (ej. 0 a 100 o 0 a 10)
                    if (notaActual >= 0) {
                        break; // Nota válida
                    } else {
                         System.out.println("La nota debe ser un valor positivo.");
                    }
                } else {
                    System.out.println("¡Error! Por favor, ingresa un número decimal o entero válido.");
                    scanner.nextLine(); // Limpiar la entrada no válida
                }
            }
            
            // 3. Actualizar estadísticas
            
            // Suma total para el promedio
            sumaNotas += notaActual;
            
            // Actualizar la nota más alta
            if (notaActual > notaMasAlta) {
                notaMasAlta = notaActual;
            }
            
            // Actualizar la nota más baja
            if (notaActual < notaMasBaja) {
                notaMasBaja = notaActual;
            }
        }
        
        // 4. Calcular el promedio general
        double promedioGeneral = sumaNotas / n;
        
        // 5. Mostrar resultados
        System.out.println("\n--- RESULTADOS ESTADÍSTICOS ---");
        System.out.printf("Promedio General: %.2f\n", promedioGeneral); // Usamos %.2f para limitar a 2 decimales
        System.out.printf("Nota más Alta: %.2f\n", notaMasAlta);
        System.out.printf("Nota más Baja: %.2f\n", notaMasBaja);
        System.out.println("---------------------------------");
    }
}
