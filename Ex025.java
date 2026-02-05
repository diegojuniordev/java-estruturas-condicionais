package Pratica2;
import java.util.Scanner;

public class Ex025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dia:");
        int dia = sc.nextInt();

        System.out.println("Mês:(1 a 12)");
        int mes = sc.nextInt();

        System.out.println("Ano:");
        int ano = sc.nextInt();

        switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12:
                if (dia >= 1 && dia <= 31) {
                    System.out.printf("A data %d/%d/%d é válida.\n", dia, mes, ano);
                } else {
                    System.out.printf("A data %d/%d/%d é inválida.\n", dia, mes, ano);
                }
                break;
            case 2:
                if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
                    if (dia >= 1 && dia <= 29) {
                        System.out.printf("A data %d/%d/%d é válida.\n", dia, mes, ano);
                    } else {
                        System.out.printf("A data %d/%d/%d é inválida.\n", dia, mes, ano);
                    }
                } else {
                    if (dia >= 1 && dia <= 28) {
                        System.out.printf("A data %d/%d/%d é válida.\n", dia, mes, ano);
                    } else {
                        System.out.printf("A data %d/%d/%d é inválida.\n", dia, mes, ano);
                    }
                }
                break;
            case 4, 6, 9, 11:
                if (dia >= 1 && dia <= 30) {
                    System.out.printf("A data %d/%d/%d é válida.\n", dia, mes, ano);
                } else {
                    System.out.printf("A data %d/%d/%d é inválida.\n", dia, mes, ano);
                }
                break;
            default:
                System.out.println("O mês inserido está invalido.");
                break;
        }

        sc.close();
    }
}