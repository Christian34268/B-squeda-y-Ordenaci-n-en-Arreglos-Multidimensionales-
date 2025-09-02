/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programa1_busqueda2d.jav;
public class Programa2_Ordenacion2DJava {
    public static void main(String[] args) {
        //Declarar una matriz 3x3 
        int [][] matriz = {{4, 3, 1},{2, 7, 9},{5,6,8}};
        
        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // Bubble Sort
        ordenarMatriz(matriz);

        System.out.println("Matriz ordenada (de menor a mayor):");
        imprimirMatriz(matriz);
    }
     
     // Método que ordena toda la matriz usando Bubble Sort
    public static void ordenarMatriz(int[][] matriz) {
        int n = 3;
        int[] temp = new int[n * n]; // Arreglo temporal de 9 elementos

       // Copiar todos los elementos de la matriz al arreglo temporal
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                temp[index++] = matriz[i][j];
            }
        }
        // Se Aplica Bubble Sort al arreglo temporal
        int total = temp.length;
        boolean intercambiado;
        for (int i = 0; i < total - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < total - i - 1; j++) {
                if (temp[j] > temp[j + 1]) {
                    // Intercambiar
                    int aux = temp[j];
                    temp[j] = temp[j + 1];
                    temp[j + 1] = aux;
                    intercambiado = true;
                }
            }
            if (!intercambiado) break; 
        }

        //  Se vuelve a copiar los elementos ordenados a la matriz
        index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = temp[index++];
            }
        }
    }

    // Método para imprimir la matriz 3x3
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); 
        }
        System.out.println(); 
    }
}
