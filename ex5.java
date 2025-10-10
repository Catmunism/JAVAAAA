
abstract class EstadoVeiculo {
    abstract void mover();
    abstract void parado();
}


class Veiculo extends EstadoVeiculo {
    private String marca;
    private String modelo;
    private int velocidade;

    public Veiculo(String marca, String modelo, int velocidade) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = velocidade;
    }

  
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getVelocidade() { return velocidade; }
    public void setVelocidade(int velocidade) { this.velocidade = velocidade; }

    public void modoAcelerar() {
        System.out.println("O veículo está a acelerar.");
    }

    @Override
    void mover() {
        System.out.println("Veículo a andar");
    }

    @Override
    void parado() {
        System.out.println("Veículo parado");
    }
}


class Carro extends Veiculo {
    private int numeroPortas;
    private boolean descapotavel;

    public Carro(String marca, String modelo, int velocidade, int numeroPortas, boolean descapotavel) {
        super(marca, modelo, velocidade);
        this.numeroPortas = numeroPortas;
        this.descapotavel = descapotavel;
    }

    @Override
    public void modoAcelerar() {
        System.out.println("O carro acelera suavemente com o pedal.");
    }
}


class Mota extends Veiculo {
    public Mota(String marca, String modelo, int velocidade) {
        super(marca, modelo, velocidade);
    }

    @Override
    public void modoAcelerar() {
        System.out.println("A mota acelera rapidamente com o punho.");
    }
}


public class Main {
    public static void main(String[] args) {
        Carro c = new Carro("Toyota", "Yaris", 120, 4, false);
        Mota m = new Mota("Yamaha", "R1", 200);

        c.modoAcelerar();
        m.modoAcelerar();

        c.mover();
        m.parado();
    }
}
