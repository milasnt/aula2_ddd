import java.util.Scanner;

public class PrimeiroPrograma {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome = "";
        int idade = 0;

        System.out.println("Digite seu nome: ");
        nome = scanner.nextLine();

        System.out.println("Digite sua idade: ");
        idade = scanner.nextInt();

        System.out.println("Bem-vindo(a)," + nome + ". \nVocê tem " + idade + " anos.");

    }
}
