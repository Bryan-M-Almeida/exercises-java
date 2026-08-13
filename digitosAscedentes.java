import java.util.Scanner;

public class digitosAscedentes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        boolean ordenado = true;

        int anterior = n % 10;
        n /= 10;

        while (n > 0) {
            int digito = n % 10;

            if (digito >= anterior) {
                ordenado = false;
            }

            anterior = digito;
            n /= 10;
        }

        System.out.println(ordenado);
    }
}