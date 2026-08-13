import java.util.Scanner;

public class primoCercano {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int numero = n + 1;

        while (true) {
            int divisores = 0;

            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    divisores++;
                }
            }

            if (divisores == 2) {
                break;
            }

            numero++;
        }

        System.out.println(numero);
    }
}