import java.sql.SQLOutput;
import java.util.Scanner;

public class Media {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double num1 = 0;
        double num2 = 0;
        double num3 = 0;
        double media = 0.0;

        System.out.println("Calculadora de média!");
        System.out.println("Digite o primeiro número: ");
        num1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = scanner.nextDouble();

        System.out.print("Digite o terceiro número: ");
        num3 = scanner.nextDouble();

        media = (num1 + num2 + num3)/3;

        System.out.println("Sua média é: " + media);






    }
}
