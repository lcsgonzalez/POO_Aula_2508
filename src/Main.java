public class Main {
    public static void main(String[] args) {
        Motor motor1 = new Motor(100);
        Motor motor2 = new Motor(200);

        Veiculo veiculo = new Veiculo("Hyundai","HB20",motor2);
        Carro carro = new Carro("Peugeot","208",motor1,2);

        veiculo.descricao();
        carro.descricao();
    }
}
