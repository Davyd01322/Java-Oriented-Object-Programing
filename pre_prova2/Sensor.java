public abstract class Sensor {
    public void conectar() {
        System.out.println("Conectando...");
    }

    public abstract double lerValor();
}
