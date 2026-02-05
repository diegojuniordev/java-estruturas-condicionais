package Pratica2;
import java.util.Scanner;

public class Ex023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite os 3 lados do triangulo:");
        double A = sc.nextDouble();
        double B = sc.nextDouble();
        double C = sc.nextDouble();

        if (A + B > C && A + C > B && B + C > A) {
            if (A == B && B == C) {
                System.out.println("É possível formar um triagnulo equilátero");
            } else if (A == B && A != C || A == C && A != B || B == C && B != A) {
                System.out.println("É possível formar um triagnulo isósceles");
            } else if (A != B && A != C && B != C) {
                System.out.println("É possível formar um triagnulo escaleno");
            }
        } else {
            System.out.println("Não é possível formar um triângulo");
        }


        sc.close();
    }
}