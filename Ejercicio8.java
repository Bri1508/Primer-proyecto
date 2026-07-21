/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio8;

/**
 *
 * @author Brithany Juleixy Carrion Peralta
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String contrasenaCorrecta = "java2026";
        String contrasenaIngresada;

        do {
            System.out.println("Ingrese la contrasenia");
            contrasenaIngresada = teclado.nextLine();
        } while (!contrasenaIngresada.equals(contrasenaCorrecta));

        System.out.println("Acceso concedido.");
    }
}
