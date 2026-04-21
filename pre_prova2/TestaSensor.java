public class TestaSensor {
    public static void main(String[] args) {
        Sensor p = null;

        p = new SensorTemperatura(10111);
        double leitura = p.lerValor();
        System.out.println(leitura);
    }
}