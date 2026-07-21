/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.deber;

import java.util.Scanner;

/**
 *
 * @author Jule
 */
public class Deber {

    public static void main(String[] args) { 
        Scanner teclado = new Scanner(System.in);
        String nombre;
        int edad;
        String carrera;
        double estatura;
        
        System.out.println("Ingresar nombre");
         nombre = teclado.nextLine();
         
        System.out.println("Ingrese edad");
         edad = teclado.nextInt();
        
        teclado.nextLine();
         
        System.out.println("Ingrese su Carrera");
         carrera = teclado.nextLine();
         
        System.out.println("Ingrese su estatura");
         estatura = teclado.nextDouble();
         
        System.out.println(" DATOS INGRESADOS");
        System.out.println( "Nombre " + nombre );
        System.out.println( "Su edad " + edad );
        System.out.println( "Su carrera " + carrera );
        System.out.println( "Su estatura " + estatura );
        
       
    }
}
