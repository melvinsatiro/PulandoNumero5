import java.util.Scanner;

public class PulandoNumero5 {

    public static void main(String[] args) {

        System.out.println("Digite um número:");

        Scanner scanner = new Scanner(System.in);

        int numeroo = scanner.nextInt();


        for (int numero = 0; numero <= numeroo; numero++) {

            if(numero % 10 == 5) {

                continue;
            }

            System.out.println(numero);



        }


    }
}
