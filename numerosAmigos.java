import java.util.Scanner;

public class numerosAmigos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int somaA = 0;
        int somaB = 0;

        for (int i = 1; i < a; i++) {
            if (a % i == 0) {
                somaA += i;
            }
        }

        for (int i = 1; i < b; i++) {
            if (b % i == 0) {
                somaB += i;
            }
        }

        System.out.println(somaA == b && somaB == a);
    }
}