public class Carro extends Veiculo {
    Carro(String id) {
        super(id, "Carro");
    }

    public double calcularValor(int horaSaida) {
        double tempo = horaSaida - this.getEntrada();
        tempo /= 10;

        if (tempo < 5.0) {
            tempo = 5.0;
        }

        return tempo;
    }
}