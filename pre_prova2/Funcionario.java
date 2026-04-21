public abstract class Funcionario {
    private String nome;

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void exibirInfo() {
        System.out.println(String.format("Nome: %s", this.nome));
    }

    public abstract double calcularPagamento();
}
