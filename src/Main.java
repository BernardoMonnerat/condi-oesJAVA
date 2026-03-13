import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int n = 2;
        int maior = Integer.MIN_VALUE;
        int primeiro = 0;

        System.out.println("Digite 2 numeros inteiros por favor: ");

            for (int i = 0; i < 2; i++) {
                int num = sc.nextInt();

                if (i == 0) {
                    primeiro = num; // guarda o primeiro número
                }

                if (num > maior) {
                    maior = num;
                }

                if (i == 1 && num == primeiro) {
                    System.out.println("Os numeros sao iguais");
                }
        }

        System.out.println("O maior número é: " + maior);


    }
}
