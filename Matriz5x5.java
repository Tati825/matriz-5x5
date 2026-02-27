/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.matriz5x5;
import java.util.Scanner;
/**
 *
 * @author UsuarioPC
 */
public class Matriz5x5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        System.out.println("Ingrese los valores de la matriz 5x5");
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                System.out.print("Entrada ["+i+"]["+j+"]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println("\nLa matriz generada es: ");
        for (int i=0; i<5;i++){
            for(int j=0; j<5; j++){
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }
}
