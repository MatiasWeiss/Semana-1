/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad6;

/**
 *
 * @author Matias
 */

// Lee dos enteros, muestra división entera y con decimales
import java.util.Scanner;

public class Actividad6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer numero entero: ");
        int a = scanner.nextInt();

        System.out.print("Ingresa el segundo numero entero: ");
        int b = scanner.nextInt();

        // Evitar división por cero
        if (b == 0) {
            System.out.println("Error: division por cero");
        } else {
            // División entera (pierde decimales)
            System.out.println("Division (entera): " + (a / b));
            // Conversión a double para conservar decimales
            System.out.println("Division (decimal): " + ((double) a / b));
        }

        scanner.close();
    }
}
