import java.util.Scanner;

public class Serie {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int valor = 1;
        int incremento = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(valor + " ");

            valor += incremento;
            incremento++;
        }
    }
}