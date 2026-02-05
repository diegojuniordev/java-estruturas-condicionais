package Pratica2;
import java.util.Scanner;

public class Ex013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número:");
        int x = sc.nextInt();

        if (x % 3 == 0) {
            System.out.println("É divisível por 3");
        } else {
            System.out.println("Não é divisível por 3");
        }


        sc.close();
    }
}