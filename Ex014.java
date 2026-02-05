package Pratica2;
import java.util.Scanner;

public class Ex014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite dois números:");
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x > y) {
            System.out.printf("Maior = %d\nDiferença = %d\n", x, x - y);
        } else {
            System.out.printf("Maior = %d\nDiferença = %d\n", y, y - x);
        }

        sc.close();
    }
}