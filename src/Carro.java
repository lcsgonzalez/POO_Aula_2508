public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, Motor motor, int numeroPortas) {
        super(marca, modelo, motor);
        this.numeroPortas = numeroPortas;
    }

    public Carro() {
        super();
        this.numeroPortas = 0;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public void descricao(){
        System.out.printf("Marca: %s \n Modelo: %s \n Potência: %d \n N Portas: %d",getMarca(),getModelo(),getMotor().getPotencia(),numeroPortas);
    }
}
