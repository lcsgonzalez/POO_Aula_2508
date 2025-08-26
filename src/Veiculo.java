public class Veiculo {
    private String marca;
    private String modelo;
    private Motor motor;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public Veiculo(String marca, String modelo, Motor motor) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
    }

    public Veiculo() {
        this.marca = "";
        this.modelo = "";
        this.motor = new Motor();
    }

    public void descricao(){
        System.out.printf("Marca: %s \n Modelo: %s \n Potência: %d",marca,modelo,motor.getPotencia());
    }
}
