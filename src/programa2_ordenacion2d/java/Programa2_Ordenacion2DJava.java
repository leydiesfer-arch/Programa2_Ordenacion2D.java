/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programa2_ordenacion2d.java;

import java.util.Arrays;

/**
 *
 * @author leydiesfer-arch
 */
public class Programa2_Ordenacion2DJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] matriz = {
            {5, 4, 7},
            {4, 9, 2},
            {1, 6, 3}
        };

        System.out.println("Matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        int filaOrdenar = 1;
        Arrays.sort(matriz[filaOrdenar]);

        System.out.println("Matriz con la fila " + filaOrdenar + " ordenada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
    }
    
