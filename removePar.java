import java.util.Scanner;

public class removePar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int resultado = 0;
        int posicao = 1;

        while (n > 0) {
            int digito = n % 10;

            if (digito % 2 != 0) {
                resultado += digito * posicao;
                posicao *= 10;
            }

            n /= 10;
        }

        System.out.println(resultado);
    }
}