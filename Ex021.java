package Pratica2;
import java.util.Scanner;

public class Ex021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual dessa operações deseja realizar?\n1 - Soma\n2 - Subtração\n3 - Multiplicação\n4 - Divisão");
        int op = sc.nextInt();
        int n1, n2;
        switch (op) {
            case 1:
                System.out.println("Digite dois números:");
                n1 = sc.nextInt();
                n2 = sc.nextInt();
                System.out.printf("%d + %d = %d", n1, n2, n1 + n2);
                break;
            case 2:
                System.out.println("Digite dois números:");
                n1 = sc.nextInt();
                n2 = sc.nextInt();
                System.out.printf("%d - %d = %d", n1, n2, n1 - n2);
                break;
            case 3:
                System.out.println("Digite dois números:");
                n1 = sc.nextInt();
                n2 = sc.nextInt();
                System.out.printf("%d * %d = %d", n1, n2, n1 * n2);
                break;
            case 4:
                System.out.println("Numerador:");
                n1 = sc.nextInt();
                System.out.println("Denominador:");
                n2 = sc.nextInt();
                if (n2 == 0) {
                    System.out.println("Não é possivel realizar divisão por 0");
                    break;
                }
                double result = (double) n1 / n2;
                System.out.printf("%d / %d = %.1f\n", n1, n2, result);
                break;
            default:
                System.out.println("Opção invalida.");
        }

        sc.close();
    }
}