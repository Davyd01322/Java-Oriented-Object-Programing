public class TestaFuncionario {
    public static void main(String[] args) {
        Funcionario[] fcnr = new Funcionario[10];

        fcnr[0] = new FuncionarioAssalariado(1400, "Joao");
        fcnr[1] = new FuncionarioAssalariado(3400, "Maria");
        fcnr[2] = new FuncionarioHorista(1.5, 147, "Mario");
        fcnr[3] = new FuncionarioHorista(1.5, 147, "Marta");
        fcnr[4] = new FuncionarioAssalariado(1400, "Joaquim");
        fcnr[5] = new FuncionarioAssalariado(3400, "Fernando");
        fcnr[6] = new FuncionarioHorista(1.5, 147, "Renata");
        fcnr[7] = new FuncionarioHorista(1.5, 147, "Roberta");
        fcnr[8] = new FuncionarioHorista(1.5, 147, "Ingrid");
        fcnr[9] = new FuncionarioAssalariado(1400, "Rodrigo");

        for (Funcionario f : fcnr) {
            System.out.println(String.format("%s recebe %.2f",f.getNome(),f.calcularPagamento()));
        }

    }
}