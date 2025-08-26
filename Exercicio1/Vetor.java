package Aula03.Exercicio1;

import java.util.Arrays;
import java.util.Scanner;

public class Vetor {
    private String[] elementos;
    //Valores ja inseridos
    private int tamanho;


    public Vetor(int capacidade) {
        this.elementos = new String[capacidade];
        this.tamanho = 0;
    }

    public int tamanho() {
        return this.tamanho;
    }


    public void inserir(String elemento) {
        if (tamanho == elementos.length) {
            aumentarCapacidade();

        }
        this.elementos[tamanho] = elemento;
        tamanho++;
    }

    public void inserir(String elemento, int indice) {
        if (indice < 0 || indice > tamanho) {
            System.out.println("Indice invalido");
        } else if (tamanho < elementos.length) {
            for (int i = tamanho; i > indice; i--) {
                elementos[i] = elementos[i - 1];
            }
            this.elementos[indice] = elemento;
            tamanho++;
        }
    }

    public void alterar(int indice, String elemento) {
        if (indice < 0 || indice > tamanho) {
            System.out.println("Indice invalido");
        } else {
            elementos[indice] = elemento;
        }

    }

    public String obter(int indice) {
        if (indice >= 0 || indice < tamanho) {
            return this.elementos[indice];
        }

        return null;
    }

    public void removerPorIndice(int indice) {
        if (indice >= 0 && indice < tamanho) {
            for (int i = indice; i < tamanho; i++) {
                this.elementos[i] = this.elementos[i + 1];

            }
            this.elementos[tamanho] = null;
            tamanho--;
        }
    }

    public void removerPorElemento(String elemento) {
        for (int i = 0; i < tamanho; i++) {
            if (this.elementos[i].equals(elemento)) {
                this.elementos[i] = this.elementos[tamanho - 1];
                tamanho--;
            }

        }

    }

    public boolean existe(String elemento) {
        for (int i = 0; i < tamanho; i++) {
            if (this.elementos[i].equals(elemento)) {
                System.out.println("Elemento " + elemento + " ja existe");
                return true;
            }

            }

        System.out.println("Elemento " + elemento + " Não  existe");
        return false;
    }

    public void tamanhoAtual(){
            System.out.println(tamanho );

    }

    public boolean vazio(){
            if(tamanho == 0){
                System.out.println("Está vazio");
                return true;
            }


        System.out.println("Não esta vazio");
        return false;

    }

    public void limpar(){
        for (int i = 0; i < tamanho; i++) {
            this.elementos[i] = null;
            System.out.println("Todos os elementos foram limpados");
        }
    }


    public void aumentarCapacidade() {
        if (tamanho == elementos.length) {
            String[] novoVetor = new String[elementos.length * 2];
            for (int i = 0; i < tamanho; i++) {
                novoVetor[i] = elementos[i];
            }
            elementos = novoVetor;
        }
    }

    @Override
    public String toString() {
        String texto = "[";
        for (int i = 0; i < tamanho; i++) {
            texto += elementos[i];
            if (i != tamanho - 1) {
                texto += ", ";
            }
        }
        texto += "]";

        return texto;
    }
}
