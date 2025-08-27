package Aula03.Exercicio2;

public class Main {
    public static void main(String[] args) {
        int[][] valores = {
                {40, 40, 40, 56},
                {23, 91, 5, 68},
                {42, 77, 40, 63},
                {88, 30, 7, 50},
                {14, 99, 26, 41}
        };
        Matriz matriz = new Matriz(valores);
//        matriz.listarMatriz();
        matriz.menorValor();
        matriz.maiorValor();
        matriz.mediaMatriz();
        matriz.totalMatriz();
        matriz.numeroMatriz(40);

//

    }



}
