/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sem13;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class SEM13 {
    public static double calcularPromedio(double n1, double n2) {
        double promedio = (n1 + n2) / 2;
        return promedio;
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("--- Sistema de Calificaciones ---");
        System.out.print("Ingrese la primera nota: ");
        double notaA = entrada.nextDouble();
        System.out.print("Ingrese la segunda nota: ");
        double notaB = entrada.nextDouble();
        double resultadoFinal = calcularPromedio(notaA, notaB); 
        System.out.println("El promedio final del estudiante es: " + resultadoFinal);
        entrada.close();
    }
}