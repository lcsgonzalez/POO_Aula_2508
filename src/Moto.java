public class Moto extends Veiculo{
    private int cilindradas;

    public Moto(String marca, String modelo, Motor motor, int cilindradas) {
        super(marca, modelo, motor);
        this.cilindradas = cilindradas;
    }

    public Moto() {
        super();
        this.cilindradas = 0;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public void descricao(){
        System.out.printf("Marca: %s \n Modelo: %s \n Potência: %d \n " +
                "Cilindradas: %d",getMarca(),getModelo(),
                getMotor().getPotencia(),cilindradas);
    }
}
