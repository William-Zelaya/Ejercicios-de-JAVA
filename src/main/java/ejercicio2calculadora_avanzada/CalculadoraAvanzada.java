/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2calculadora_avanzada;

/**
 *
 * @author william
 */
import java.util.Scanner;
public class CalculadoraAvanzada {
    
    
    //Aqui creamos un método estático que contiene toda la lógica de la calculadora
    public static void ejecutar(Scanner entrada){
      int opcion;
      
      do {
      System.out.println("\n====================================");
            System.out.println("     Calculadora Avanzada");
            System.out.println("====================================");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia (x^y)");
            System.out.println("6. Raíz cuadrada");
            System.out.println("0. Volver al menú principal");
            System.out.println("====================================");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // Limpia el buffer del scanner
            
              // Si la opción no es salir, procesamos la operación
            if (opcion != 0) {
                procesarOpcion(opcion, entrada);
      } 
    
    }while (opcion !=0);
        System.out.println("Regresando al menu principal...");
}

    // Método auxiliar para no tener un switch gigante en el método ejecutar
    private static void procesarOpcion(int opcion, Scanner entrada) {
        double num1, num2, resultado;
        
        switch (opcion) {
            case 1: // Suma
                System.out.print("Ingrese el primer número: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                num2 = entrada.nextDouble();
                resultado = num1 + num2;
                System.out.printf("Resultado: %.2f + %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 2: // Resta
                System.out.print("Ingrese el primer número: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                num2 = entrada.nextDouble();
                resultado = num1 - num2;
                System.out.printf("Resultado: %.2f - %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 3: // Multiplicación
                System.out.print("Ingrese el primer número: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el segundo número: ");
                num2 = entrada.nextDouble();
                resultado = num1 * num2;
                System.out.printf("Resultado: %.2f * %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 4: // División
                System.out.print("Ingrese el dividendo: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el divisor: ");
                num2 = entrada.nextDouble();
                if (num2 == 0) {
                    System.out.println("Error: No se puede dividir entre cero.");
                } else {
                    resultado = num1 / num2;
                    System.out.printf("Resultado: %.2f / %.2f = %.2f%n", num1, num2, resultado);
                }
                break;
            case 5: // Potencia
                System.out.print("Ingrese la base: ");
                num1 = entrada.nextDouble();
                System.out.print("Ingrese el exponente: ");
                num2 = entrada.nextDouble();
                resultado = Math.pow(num1, num2);
                System.out.printf("Resultado: %.2f ^ %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 6: // Raíz cuadrada
                System.out.print("Ingrese el número: ");
                num1 = entrada.nextDouble();
                if (num1 < 0) {
                    System.out.println("Error: No se puede calcular la raíz de un número negativo.");
                } else {
                    resultado = Math.sqrt(num1);
                    System.out.printf("Resultado: La raíz cuadrada de %.2f es %.2f%n", num1, resultado);
                }
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
        }
        entrada.nextLine(); // Limpia el buffer después de leer un double
    }
    
    }
