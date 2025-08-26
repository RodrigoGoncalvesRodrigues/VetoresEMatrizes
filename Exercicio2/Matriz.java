package Aula03.Exercicio2;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Matriz {
    private int[][] matriz;
    private int linha;
    private int coluna;

    public Matriz(int[][] valores) {
        this.linha = valores.length;
        this.coluna = valores[0].length;
        this.matriz = valores;


    }

    public int[][] getMatriz() {
        return matriz;
    }

    public void setMatriz(int[][] matriz) {
        this.matriz = matriz;
    }

    public int getLinha() {
        return linha;
    }

    public void setLinha(int linha) {
        this.linha = linha;
    }

    public int getColuna() {
        return coluna;
    }

    public void setColuna(int coluna) {
        this.coluna = coluna;
    }

    public void listarMatriz() {
        for (int i = 0; i < linha; i++) {
            for (int j = 0; j < coluna; j++) {
                System.out.print(" Linhas " + i +" Colunas: " + j + " Valor: " + matriz[i][j]);
            }
        }
    }





    public void menorValor() {
        int menorValor = matriz[0][0] ;
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                if( matriz[i][j] < menorValor ){
                    menorValor = matriz[i][j];


                }
            }
            System.out.println(" \n Menor valor: " + menorValor);
        }



    }
    public void maiorValor() {
        int maiorValor = matriz[0][0];
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                if(matriz[i][j] > maiorValor){
                    maiorValor = matriz[i][j];


                }
            }
        }
        System.out.println(" \n Maior valor: " + maiorValor);
    }
    public void mediaMatriz() {
         int contador = 0;
         int total = 0;
         for( int i = 0; i < matriz.length; i ++){
             for(int j = 0; j < matriz[i].length; j++){
                 contador ++;
                 total += matriz[i][j];

             }

         }
        double soma = (double) total / contador;
        System.out.println(soma);

    }

    public void totalMatriz(){
        int total = 0;
        for( int i = 0; i < matriz.length; i ++){
            for(int j = 0; j < matriz[i].length; j ++){
                total += matriz[i][j];

            }
        }
        System.out.println(total);
    }

    public void numeroMatriz(int numero){
        int contador = 0;
        for( int i = 0; i < matriz.length; i ++){
            for(int j = 0; j < matriz[i].length; j ++){
                if( matriz[i][j] == numero){
                    contador ++;


                }
            }
        }
        System.out.println(" O numero escolhido aparece " + contador + " de vezes na Matriz");
    }


    @Override
    public String toString() {
        return "Matriz{" +
                ", linha=" + linha +
                ", coluna=" + coluna +
                '}';
    }
}
