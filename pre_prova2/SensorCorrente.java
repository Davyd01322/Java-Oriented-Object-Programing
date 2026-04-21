public class SensorCorrente extends Sensor {
    double dado;

    SensorCorrente(double dado) {
        this.dado = dado;
    }

    public double lerValor() {
        super.conectar();
        return dado;
    }
}