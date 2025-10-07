import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for(int i = 0; i < N; i++) {
           double numero1 = sc.nextDouble();
           double numero2 = sc.nextDouble();

           if(numero2 == 0){
               System.out.println("divisao impossivel");
           } else {
               double resultado = numero1 / numero2;
               System.out.println(resultado);
           }
        }

    }
}