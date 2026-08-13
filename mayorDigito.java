import java.util.Scanner;

public class mayorDigito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int maior = 0;

        while (n > 0) {
            int digito = n % 10;

            if (digito > maior) {
                maior = digito;
            }

            n /= 10;
        }

        System.out.println(maior);
    }
}