/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8inventario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



/**
 *
 * @author william
 */
public class SistemaInventario {
    
    // Lista para almacenar los objetos Producto
    private static List<Producto> inventario = new ArrayList<>();

    /**
     * Método estático para ejecutar el sistema de inventario.
     * @param scanner Objeto Scanner pasado desde la clase principal (Main).
     */
    public static void ejecutar(Scanner scanner) {
        int opcion;

        do {
            mostrarMenu();
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea
                
                switch (opcion) {
                    case 1:
                        registrarProducto(scanner);
                        break;
                    case 2:
                        mostrarProductos();
                        break;
                    case 3:
                        calcularValorTotalInventario();
                        break;
                    case 4:
                        System.out.println("Saliendo del Sistema de Inventario.");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } else {
                System.out.println("¡Error! Por favor, ingrese un número del menú.");
                scanner.nextLine(); // Limpiar entrada no válida
                opcion = 0; // Para asegurar que el bucle continúe
            }
            
        } while (opcion != 4);
    }
    
    private static void mostrarMenu() {
        System.out.println("\n--- SISTEMA DE INVENTARIO ---");
        System.out.println("1. Registrar producto");
        System.out.println("2. Mostrar productos registrados");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    // --- OP. 1: REGISTRAR PRODUCTO ---
    private static void registrarProducto(Scanner scanner) {
        System.out.println("\n--- REGISTRAR PRODUCTO ---");
        
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine();
        
        double precio = obtenerEntradaDouble(scanner, "Precio unitario: $");
        int cantidad = obtenerEntradaInt(scanner, "Cantidad en stock: ");
        
        // Crear y añadir el nuevo objeto Producto al ArrayList
        Producto nuevoProducto = new Producto(nombre, precio, cantidad);
        inventario.add(nuevoProducto);
        
        System.out.println("✅ Producto registrado exitosamente: " + nombre);
    }

    // --- OP. 2: MOSTRAR PRODUCTOS ---
    private static void mostrarProductos() {
        if (inventario.isEmpty()) {
            System.out.println("\nEl inventario está vacío. No hay productos registrados.");
            return;
        }
        
        System.out.println("\n--- PRODUCTOS REGISTRADOS (" + inventario.size() + ") ---");
        for (int i = 0; i < inventario.size(); i++) {
            // Se usa el método toString() definido en la clase Producto
            System.out.println((i + 1) + ". " + inventario.get(i)); 
        }
    }

    // --- OP. 3: CALCULAR VALOR TOTAL ---
    private static void calcularValorTotalInventario() {
        if (inventario.isEmpty()) {
            System.out.println("\nEl inventario está vacío. El valor total es $0.00");
            return;
        }
        
        double valorTotal = 0.0;
        
        // Recorrer la lista y sumar el valor total de cada producto
        for (Producto p : inventario) {
            valorTotal += p.calcularValorTotal();
        }
        
        System.out.println("\n--- VALOR TOTAL DEL INVENTARIO ---");
        System.out.printf("El valor total de todo el inventario es: $%.2f\n", valorTotal);
        System.out.println("------------------------------------");
    }
    
    // --- MÉTODOS AUXILIARES DE VALIDACIÓN ---
    
    /** Intenta obtener un entero positivo con manejo de errores */
    private static int obtenerEntradaInt(Scanner scanner, String mensaje) {
        int valor = -1;
        while (valor < 0) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                scanner.nextLine();
                if (valor < 0) {
                    System.out.println("La cantidad debe ser un entero no negativo.");
                }
            } else {
                System.out.println("Entrada no válida. Por favor, ingrese un número entero.");
                scanner.nextLine();
            }
        }
        return valor;
    }
    
    /** Intenta obtener un double positivo con manejo de errores */
    private static double obtenerEntradaDouble(Scanner scanner, String mensaje) {
        double valor = -1.0;
        while (valor < 0) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                valor = scanner.nextDouble();
                scanner.nextLine();
                if (valor < 0) {
                    System.out.println("El precio debe ser un valor no negativo.");
                }
            } else {
                System.out.println("Entrada no válida. Por favor, ingrese un número decimal o entero.");
                scanner.nextLine();
            }
        }
        return valor;
    }
}
