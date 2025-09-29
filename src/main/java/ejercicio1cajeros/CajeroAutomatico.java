/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package ejercicio1cajeros;

import java.util.Scanner;

public class CajeroAutomatico {

    private static double saldo = 500.00;

    public static void ejecutar(Scanner entrada) {

        int opcion;

        do {
            System.out.println("====================================");
            System.out.println(" Cajero Automático");
            System.out.println("====================================");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir al menú principal");
            System.out.println("====================================");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // 👈 limpia el Enter

            switch (opcion){
                case 1:
                    System.out.printf("\nSaldo actual: %.2f%n", saldo);
                    break;
                case 2:
                    System.out.print("\nIngrese la cantidad a depositar: $");
                    double deposito = entrada.nextDouble();
                    entrada.nextLine(); // 👈 limpia el Enter
                    if (deposito > 0 ){
                        saldo += deposito;
                        System.out.printf("\nDepósito exitoso. Nuevo saldo: %.2f%n", saldo);
                    } else {
                        System.out.println("Cantidad inválida");
                    }
                    break;
                case 3:
                    System.out.print("\nIngrese la cantidad a retirar: $");
                    double retiro = entrada.nextDouble();
                    entrada.nextLine(); // 👈 limpia el Enter
                    if (retiro > 0 && retiro <= saldo){
                        saldo -= retiro;
                        System.out.printf("\nRetiro exitoso. Nuevo saldo: %.2f%n", saldo);
                    } else {
                        System.out.println("Cantidad inválida o fondos insuficientes");
                    }
                    break;
                case 4:
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida, intenta de nuevo");
            }
            System.out.println("");
            
        } while (opcion != 4);
    }
}
