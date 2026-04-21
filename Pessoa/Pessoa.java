public class Pessoa {
    private String nome;    // atributo

    public Pessoa(){ // Um construtor, quando se cria um objeto de uma classe é essa função que será criada
        this.nome = "Marcos";
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void imprimirMensagem(){
        System.out.println("Mensagem");
    }

}
