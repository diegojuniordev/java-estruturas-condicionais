package Pratica2;
import java.util.Scanner;

public class Ex019 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Código do produto:");
        int cod = sc.nextInt();

        switch (cod) {
            case 1:
                System.out.println("Alimento não-perecível");
                break;
            case 2:
                System.out.println("Alimento perecível");
                break;
            case 3:
                System.out.println("Higiene pessoal");
                break;
            case 4:
                System.out.println("Material de limpeza");
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        sc.close();
    }
}