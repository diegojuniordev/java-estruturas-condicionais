package Pratica2;
import java.util.Scanner;

public class Ex017 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite 3 notas:");
        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double nota3 = sc.nextDouble();

        double media = (nota1 + nota2 + nota3 * 2) / 4;
        if (media >= 60.00) {
            System.out.printf("Aprovado com %.1f de média!", media);
        } else {
            System.out.printf("Reprovado com %.1f de média!", media);
        }

        sc.close();
    }
}