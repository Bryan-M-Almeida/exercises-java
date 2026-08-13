import java.util.Scanner;

public class promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int soma = 0;
        int quantidade = 0;

        while (n > 0) {
            int digito = n % 10;
            soma += digito;
            quantidade++;
            n /= 10;
        }

        double media = (double) soma / quantidade;

        System.out.println(media);
    }
}