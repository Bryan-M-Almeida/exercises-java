import java.util.Scanner;

public class somaDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int soma = 0;

        while (n > 0) {
            int digito = n % 10;
            soma += digito;
            n /= 10;
        }

        System.out.println(soma);
    }
}