package Exercicios_Aula13;

public class TesteReceita {
    public static void main(String[] args) {
        Receita receita = new Receita();
        receita.nome = "Bolo de milho";
        receita.descricao = "O bolo de milho de lata no liquidificador...";
        receita.autor = "Vanessa Souza";
        receita.duracao = 50;
        receita.dificuldade = "Muito fácil";
        receita.custo = "Custo baixo";
        receita.porcao = 10;
        receita.avaliacao = 4.8;

        System.out.println("Nome: " + receita.nome);
        System.out.println("Descricao: " + receita.descricao);
        System.out.println("Autor(a): " + receita.autor);
        System.out.println("Duração: " + receita.duracao + " minutos.");
        System.out.println("Dificuldade: " + receita.dificuldade);
        System.out.println("Custo: " + receita.custo);
        System.out.println("Porção: " + receita.porcao);
        System.out.println("Avaliação: " + receita.avaliacao + " estrelas.");



    }
}
