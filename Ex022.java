package Pratica2;
import java.util.Scanner;

public class Ex022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Base maior:");
        double basemaior = sc.nextDouble();
        System.out.println("Base menor:");
        double basemenor = sc.nextDouble();
        System.out.println("Altura:");
        double altura = sc.nextDouble();

        if (basemaior < 0 || basemenor < 0 || altura < 0) {
            System.out.println("Não é possivel calcular a área com valores abaixo de 0");
        } else {
            double area = ((basemaior + basemenor) * altura) / 2;
            System.out.printf("Área do trapézio: %.1f\n", area);
        }

        sc.close();
    }
}