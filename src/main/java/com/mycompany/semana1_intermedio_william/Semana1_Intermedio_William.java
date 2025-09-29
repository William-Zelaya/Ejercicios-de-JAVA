/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/**
 *
 * @author willliam
 */
package com.mycompany.semana1_intermedio_william;

import java.util.Scanner;
import ejercicio1cajeros.CajeroAutomatico;
import ejercicio2calculadora_avanzada.CalculadoraAvanzada;
import ejercicio3primos.NumerosPrimos;
import ejercicio4serie_fibonacci.SerieFibonacci;
import ejercicio5factorial.Factorial;
import ejercicio6_estadisticas_de_calificaciones.EstadisticasCalificaciones;
import ejercicio7adivinar_numero.AdivinarNumero;
import ejercicio8inventario.SistemaInventario;

public class Semana1_Intermedio_William {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Ejercicio 1 - Cajero Automático");
            System.out.println("2. Ejercicio 2 - Calculadora Avanzada");
            System.out.println("3. Ejercicio 3 - Numeros Primos");
            System.out.println("4. Ejercicio 4 - Serie Fibonacci");
            System.out.println("5. Ejercicio 5 - El Factorial");
            System.out.println("6. Ejercicio 6 - Estadisticas de Calificaciones");
            System.out.println("7. Ejercicio 7 - Adivinar un numero");
            System.out.println("8. Ejercicio 8 - Mini Proyecto: Sistema de Inventario");

            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpia el Enter

            switch (opcion) {
                case 1:
                    CajeroAutomatico.ejecutar(sc);
                    break;
                case 2:
                    CalculadoraAvanzada.ejecutar(sc);
                    break;
                case 3:
                    NumerosPrimos.ejecutar(sc);
                    break;
                case 4:
                    SerieFibonacci.ejecutar(sc);
                    break;
                case 5:
                    Factorial.ejecutar(sc);
                    break;
                case 6:
                    EstadisticasCalificaciones.ejecutar(sc);
                    break;
                case 7:
                    AdivinarNumero.ejecutar(sc);
                    break;
                case 8:
                    SistemaInventario.ejecutar(sc);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
