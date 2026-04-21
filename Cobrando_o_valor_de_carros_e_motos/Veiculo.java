public abstract class Veiculo {
    private String id;
    private String tipo;
    private int horaEntrada;

    Veiculo(String id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public void setEntrada(int horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public int getEntrada() {
        return horaEntrada;
    }

    public String getTipo() {
        return tipo;
    }

    public String getId() {
        return id;
    }

    public abstract double calcularValor(int horaSaida);

    public String toString() {
        return String.format(
                "%10s-:-%10s-:-%s", // alinhar a direita 10 caracteres inserindo espaços
                this.tipo,
                this.id,
                this.horaEntrada)
                .replace(' ', '_') // substituir espaço por underline
                .replace('-', ' '); // substituir hífen por espaço
    }
}