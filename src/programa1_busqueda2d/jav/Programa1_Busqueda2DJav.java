
package programa1_busqueda2d.jav; 
public class Programa1_Busqueda2DJav {

    public static void main(String[] args) {
      
        //  Matriz 3x3
        int[][] matriz = { {1, 2, 3},{4, 7, 6},{5, 8, 9}
        };

        // Mostrar la matriz
        System.out.println("Matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); 
            
           // Eencontrar el valor determinado de la matriz 
 }
        int valorBuscado = 5;
        int[] resultado = buscarEnMatriz(matriz, valorBuscado);

        if (resultado[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en [" 
                             + resultado[0] + "][" + resultado[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado.");
        }
}
     public static int[] buscarEnMatriz(int[][] matriz, int valor) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matriz[i][j] == valor) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
                
      
    }

  
    

