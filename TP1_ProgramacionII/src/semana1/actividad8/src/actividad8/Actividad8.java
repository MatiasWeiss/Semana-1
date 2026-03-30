/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad8;

/**
 *
 * @author Matias
 */

// División entre enteros: muestra por qué se pierde la parte decimal
public class Actividad8 {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        int resultado = a / b; // 5 / 2 = 2.5 → al ser int/int el resultado es 2

        System.out.println("Resultado: " + resultado);
        // Explicación breve: al dividir dos int en Java el resultado es int; la parte decimal se descarta.
    }
}
