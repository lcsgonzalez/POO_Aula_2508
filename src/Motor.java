public class Motor {
    private int potencia;

    public Motor(int potencia) {
        if(potencia <= 0){
            return;
        }
        this.potencia = potencia;
    }

    public Motor() {
        this.potencia = 0;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        if(potencia >= 0){
            this.potencia = potencia;
        }
    }
}
