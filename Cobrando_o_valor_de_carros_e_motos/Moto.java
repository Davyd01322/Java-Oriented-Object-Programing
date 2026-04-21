public class Moto extends Veiculo {
    Moto(String id) {
        super(id, "Moto");
    }

    public double calcularValor(int horaSaida) {
        int tempo = horaSaida - this.getEntrada();
        return tempo / 20;
    }
}