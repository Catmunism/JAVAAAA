public class StockVeiculos {

    public static String[] registoVeiculos() {
        String[] marcas = {"Toyota", "Honda", "Ford", "BMW"};
        String[] modelos = {"Corolla", "Civic", "Focus", "X5"};
        int[] anos = {2018, 2020, 2017, 2022};

        String[] mensagens = new String[marcas.length];
        for (int i = 0; i < marcas.length; i++) {
            mensagens[i] = "Veículo: " + marcas[i] + " " + modelos[i] + " (" + anos[i] + ")";
        }
        return mensagens;
    }

    public static String[] detalhesVeiculos(String[] marcas, String[] modelos, int[] anos) {
        String[] detalhes = new String[marcas.length];
        for (int i = 0; i < marcas.length; i++) {
            detalhes[i] = "Marca: " + marcas[i] + " | Modelo: " + modelos[i] + " | Ano: " + anos[i];
        }
        return detalhes;
    }

    public static String[] filtrosVeiculos(String[] marcas, String[] modelos, int[] anos, int anoMinimo) {
        int count = 0;
        for (int ano : anos) {
            if (ano >= anoMinimo) count++;
        }
        String[] filtrados = new String[count];
        int j = 0;
        for (int i = 0; i < anos.length; i++) {
            if (anos[i] >= anoMinimo) {
                filtrados[j] = "Veículo filtrado: " + marcas[i] + " " + modelos[i] + " (" + anos[i] + ")";
                j++;
            }
        }
        return filtrados;
    }

    public static void main(String[] args) {
        String[] registos = registoVeiculos();
        System.out.println("=== Registos ===");
        for (String r : registos) System.out.println(r);

        String[] marcas = {"Toyota", "Honda", "Ford", "BMW"};
        String[] modelos = {"Corolla", "Civic", "Focus", "X5"};
        int[] anos = {2018, 2020, 2017, 2022};

        String[] detalhes = detalhesVeiculos(marcas, modelos, anos);
        System.out.println("\n=== Detalhes ===");
        for (String d : detalhes) System.out.println(d);

        String[] filtrados = filtrosVeiculos(marcas, modelos, anos, 2019);
        System.out.println("\n=== Filtrados (ano >= 2019) ===");
        for (String f : filtrados) System.out.println(f);
    }
}
