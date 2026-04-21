public class FuncionarioAssalariado extends Funcionario {
    private double salarioMensal;

    FuncionarioAssalariado(double salarioMensal, String nome) {
        super(nome);
        this.salarioMensal = salarioMensal;
    }

    public double calcularPagamento() {
        return salarioMensal;
    }
}