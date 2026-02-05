package Pratica2;
import java.util.Scanner;

public class Ex026 {
    public static void main(){
        Scanner sc = new Scanner (System.in);

        System.out.println("Kms rodados:");
        double km = sc.nextDouble();

        System.out.println("Gasolina gasta(em litros):");
        double litros = sc.nextDouble();

        double kmperlitro = km / litros;

        if(kmperlitro < 8){
            System.out.println("Venda o carro!");
        }else if(kmperlitro >= 8 && kmperlitro <= 12){
            System.out.println("Econômico!");
        }else{
            System.out.println("Super Econômico!");
        }

        sc.close();
    }
}
