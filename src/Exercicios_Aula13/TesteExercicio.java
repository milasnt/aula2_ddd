package Exercicios_Aula13;

public class TesteExercicio {
    public static void main(String[] args) {
        Exercicio exercicio = new Exercicio();
        exercicio.nome = "Supino";
        exercicio.tipo_exercicio = "Peitoral";
        exercicio.descricao = "É um exercício que fortalece e melhora a definição dos músculos do peitoral...";
        exercicio.num_series = 3;
        exercicio.num_repeticoes = 15;
        exercicio.carga = 70.0;
        exercicio.dificuldade = 3;

        System.out.println("Nome do exercício: " + exercicio.nome);
        System.out.println("Tipo do exercício: " + exercicio.tipo_exercicio);
        System.out.println("Descrição: " + exercicio.descricao);
        System.out.println("Número de séries: " + exercicio.num_series);
        System.out.println("Número de repetições: " + exercicio.num_repeticoes);
        System.out.println("Carga: " + exercicio.carga);
        System.out.println("Dificuldade: " + exercicio.dificuldade);
    }

}
