import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int ni = 10;
        String marca = "BMW";
        String modelo = "X5";
        String cor = "Preto";
        double cl = 2.0;
        boolean ma = false;
        int ano = 2022;

        System.out.println("Número de Identificação: " + ni);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
        System.out.println("Cilindrada: " + cl);
        if (ma == true) {
            System.out.println("Transmissão Automática: Sim");
        } else {
            System.out.println("Transmissão Automática: Não");
        }
        System.out.println("Ano de Fabrico: " + ano);
    }
}
