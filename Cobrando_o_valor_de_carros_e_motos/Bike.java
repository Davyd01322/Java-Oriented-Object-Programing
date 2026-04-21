public class Bike extends Veiculo {
    Bike(String id) {
        super(id, "Bike");
    }

    public double calcularValor(int horaSaida) {
        return 3;
    }
}