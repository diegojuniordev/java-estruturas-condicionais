package Pratica2;
import java.util.Scanner;

public class Ex016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Salário:");
        double salario = sc.nextDouble();
        System.out.println("Valor da prestação do emprestimo:");
        double emprestimo = sc.nextDouble();

        if (emprestimo > (salario * 0.20)) {
            System.out.println("Emprestimo não concedido.");
        } else {
            System.out.println("Emprestimo concedido.");
        }
        sc.close();
    }
}