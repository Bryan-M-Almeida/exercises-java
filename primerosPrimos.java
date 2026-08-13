import java.util.Scanner;

public class primerosPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int contador = 0;
        int numero = 2;
        int soma = 0;

        while (contador < n) {
            int divisores = 0;

            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    divisores++;
                }
            }

            if (divisores == 2) {
                soma += numero;
                contador++;
            }

            numero++;
        }

        System.out.println(soma);
    }
}