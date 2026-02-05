package Pratica2;
import java.util.Scanner;

public class Ex015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Sexo:");
        char sexo = sc.next().charAt(0);
        System.out.println("Idade:");
        int idade = sc.nextInt();
        System.out.println("Tempo de contribuição:");
        int contri = sc.nextInt();

        if (sexo == 'M' || sexo == 'm') {
            if (contri == 35 || idade == 65) {
                System.out.println("Têm direito à aposentadoria.");
            } else {
                System.out.println("Não têm direito à aposentadoria.");
            }
        } else if (sexo == 'F' || sexo == 'f') {
            if (contri == 30 || idade == 60) {
                System.out.println("Têm direito à aposentadoria.");
            } else {
                System.out.println("Não têm direito à aposentadoria.");
            }
        } else {
            System.out.printf("Opção inválida.\n");
        }


        sc.close();
    }
}