/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad7;

/**
 *
 * @author Matias
 */


// Corrige el error: usar nextLine() para leer texto en lugar de nextInt()
import java.util.Scanner;

public class Actividad7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        // Error original: scanner.nextInt() — eso lee un número, no texto.
        // Solución: usar nextLine() para capturar la cadena completa.
        String nombre = scanner.nextLine();

        System.out.println("Hola, " + nombre);

        scanner.close();
    }
}

