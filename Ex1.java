import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Bem-vindo ao programa!\n");

        System.out.printf("Como você se chama?\n");
        String nome = scanner.nextLine();

        System.out.printf("Prazer em conhecer você, " + nome + "!");
    }
}
