/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio7;

/**
 *
 * @author Brithany Juleixy Carrion Peralta
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.println("Ingrese numeros positivos (ingrese un numero negativo para terminar)");

        do {
            numero = teclado.nextInt();
            if (numero >= 0) {
                suma += numero;
                cantidad++;
            }
        } while (numero >= 0);

        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }

}
