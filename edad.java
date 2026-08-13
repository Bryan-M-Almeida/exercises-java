import java.util.Scanner;

public class edad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int diaNascimento = sc.nextInt();
        int mesNascimento = sc.nextInt();
        int anoNascimento = sc.nextInt();

        int diaAtual = sc.nextInt();
        int mesAtual = sc.nextInt();
        int anoAtual = sc.nextInt();

        int idade = anoAtual - anoNascimento;

        if (mesAtual < mesNascimento ||
            (mesAtual == mesNascimento && diaAtual < diaNascimento)) {
            idade--;
        }

        System.out.println(idade);
    }
}