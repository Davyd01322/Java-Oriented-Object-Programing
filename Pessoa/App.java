import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("Hello, World!");
        
        Pessoa p = new Pessoa(); // Instaciou uma nova pessoa(p aponta para um objeto do tipo pessoa)
        
        // Usando "." podemos acessar os metodos do objeto
        System.out.println(p.getNome()); // 

        p.setNome("Antonio");
        System.out.println(p.getNome());
        p.imprimirMensagem();
        
        Scanner sc = new Scanner(System.in); // O scanner é outra classe que permite que o código leia uma string do teclado
        String x = sc.nextLine(); // O método nextLine() serve para de fato ler o texto do teclado
        p.setNome(x); 
        System.out.println(p.getNome());
        sc.close(); // Vai fechar o scanner
    }
}
