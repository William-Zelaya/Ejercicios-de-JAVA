/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8inventario;

/**
 *
 * @author william
 */
public class Producto {
   private String nombre;
    private double precio;
    private int cantidad;

    // Constructor
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos Getter (necesarios para acceder a los datos)
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Método para calcular el valor total de este producto
    public double calcularValorTotal() {
        return precio * cantidad;
    }

    // Método toString para mostrar la información del producto de forma legible
    @Override
    public String toString() {
        return "Nombre: " + nombre + 
               " | Precio: $" + String.format("%.2f", precio) + 
               " | Cantidad: " + cantidad + 
               " | Valor Total: $" + String.format("%.2f", calcularValorTotal());
    } 
}
