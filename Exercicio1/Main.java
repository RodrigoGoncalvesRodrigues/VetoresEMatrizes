package Aula03.Exercicio1;

public class Main {
    public static void main(String[] args) {
        Vetor nomes = new Vetor(6);
//        nomes.inserir("A");
//        nomes.inserir("B");
//        nomes.inserir("C");
//        nomes.inserir("D");
//        System.out.println(nomes);
//        System.out.println(nomes.tamanho());
//        nomes.inserir("F",1);

//        System.out.println(nomes);
//        System.out.println(nomes.obter(4));

//        nomes.removerPorIndice(0);
//        System.out.println(nomes);

//        nomes.alterar(1,"P");
        nomes.existe("g");

        System.out.println(nomes);
//        nomes.tamanhoAtual();
//        nomes.vazio();
        nomes.limpar();




    }
}
