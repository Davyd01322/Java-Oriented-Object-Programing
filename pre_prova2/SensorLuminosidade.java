public class SensorLuminosidade extends Sensor {
    double dado;

    SensorLuminosidade(double dado) {
        this.dado = dado;
    }

    public double lerValor() {
        super.conectar();
        return dado;
    }
}