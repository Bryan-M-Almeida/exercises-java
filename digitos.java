import java.util.Scanner;

public class digitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int contador = 0;

        if (n == 0) {
            contador = 1;
        } else {
            while (n > 0) {
                n /= 10;
                contador++;
            }
        }

        System.out.println(contador);
    }
}