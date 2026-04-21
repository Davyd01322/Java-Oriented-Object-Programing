public class SensorTemperatura extends Sensor {
    double dado;

    SensorTemperatura(double dado) {
        this.dado = dado;
    }

    public double lerValor() {
        super.conectar();
        return dado;
    }
}