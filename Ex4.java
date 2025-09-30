import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int po;
        int caixa;
        int so;
        int ni = 124;
        double cili;

        System.out.println("Qual é a marca do seu veículo?");
        System.out.println("1 - Mercedes");
        System.out.println("2 - Volkswagen");
        System.out.println("3 - Outro");
        po = scanner.nextInt();

        System.out.println("Informe a cilindrada do motor:");
        cili = scanner.nextDouble();

        System.out.println("Qual é o tipo de transmissão?");
        System.out.println("1 - Automática");
        System.out.println("2 - Manual");
        caixa = scanner.nextInt();

        System.out.println("Número de Identificação atual: " + ni);
        System.out.println("Deseja alterar?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        so = scanner.nextInt();

        if (so == 1) {
            System.out.println("Digite o novo Número de Identificação:");
            ni = scanner.nextInt();
        }

        System.out.println("Resumo das informações:");
        if (po == 1 || po == 2) {
            System.out.println("Fabricante europeu");
        } else {
            System.out.println("Marca alternativa");
        }

        if (cili >= 2000) {
            System.out.println("Alto desempenho");
        } else {
            System.out.println("Desempenho regular");
        }

        if (caixa == 1) {
            System.out.println("Transmissão automática");
        } else {
            System.out.println("Transmissão manual");
        }

        System.out.println("Número de Identificação final: " + ni);
    }
}
