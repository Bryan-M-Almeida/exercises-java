import java.util.Scanner;

public class digitosDescrescentes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String numero = String.valueOf(n);

        char[] digitos = numero.toCharArray();

        for (int i = 0; i < digitos.length - 1; i++) {
            for (int j = i + 1; j < digitos.length; j++) {
                if (digitos[i] < digitos[j]) {
                    char temp = digitos[i];
                    digitos[i] = digitos[j];
                    digitos[j] = temp;
                }
            }
        }

        System.out.println(new String(digitos));
    }
}