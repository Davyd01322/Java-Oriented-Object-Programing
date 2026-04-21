public class FuncionarioHorista extends Funcionario {
    private double valorHora;
    private int horasTrabalhadas;

    FuncionarioHorista(double valorHora, int horasTrabalhadas, String nome) {
        super(nome);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double calcularPagamento() {
        return valorHora * horasTrabalhadas;
    }
}