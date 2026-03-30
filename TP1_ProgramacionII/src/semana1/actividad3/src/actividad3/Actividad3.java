/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad3;

/**
 *
 * @author Matias
 */


// Ejercicio_03: solicita nombre y edad al usuario y los muestra en pantalla
import java.util.Scanner; // Import necesario para leer desde la consola

public class Actividad3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Objeto para leer entrada del usuario

        // Pedimos y leemos el nombre (texto)
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine(); // nextLine() captura toda la línea de texto

        // Pedimos y leemos la edad (entero)
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt(); // nextInt() captura un número entero

        // Mostramos los datos ingresados
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);

        scanner.close(); // Buenas prácticas: cerrar el Scanner cuando ya no se usa
    }
}
