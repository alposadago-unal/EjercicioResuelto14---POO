/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropuesto14;
import java.util.Scanner;

public class EjercicioPropuesto14 {

    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        double x;
        
        System.out.println("Ingrese el valor del número: ");
        x = Leer.nextDouble();
        
        double valor_cuadrado = Calculos.Calcular_cuadrado(x);
        double valor_cubo = Calculos.Calcular_cubo(x);
        
        System.out.println("El valor del cuadrado es: " + valor_cuadrado);
        System.out.println("El valor del cubo es: " + valor_cubo);
    }
}
