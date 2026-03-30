/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad4;

/**
 *
 * @author Matias
 */


// Lee dos números y muestra operaciones básicas
import java.util.Scanner;

public class Actividad4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // sirve para leer lo que escribís

        System.out.print("Ingresa el primer numero: ");
        int num1 = scanner.nextInt(); // guardo el primer número

        System.out.print("Ingresa el segundo numero: ");
        int num2 = scanner.nextInt(); // guardo el segundo número

        // Calculo las operaciones
        int suma = num1 + num2;
        int resta = num1 - num2;
        int producto = num1 * num2;

        // Manejo simple de división por cero
        if (num2 == 0) {
            System.out.println("Division: error (no se puede dividir por cero)");
        } else {
            // Muestro división entera y con decimales para que se note la diferencia
            System.out.println("Division (entera): " + (num1 / num2));
            System.out.println("Division (decimal): " + ((double) num1 / num2));
        }

        // Muestro los demás resultados
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + producto);

        scanner.close(); // cierro el lector
    }
}
