import java.util.Scanner;
import java.util.ArrayList;

public class example{
    public static void main(String[] args){
        ArrayList<String> lista = new ArrayList<String>();
        Scanner reader = new Scanner(System.in);

        while(true){
            System.out.println("\nO que voce quer fazer:");
            System.out.println("1. Adicionar");
            System.out.println("2. Remover");
            System.out.println("3. Mostrar");

            String line = reader.nextLine();
            String option[] = line.split(" ");
            
            switch (option[0]) {
                case "adicionar":
                    lista.add(option[1]);                  
                    break;
                
                case "remover":
                    lista.remove(option[1]);
                    break;

                case "mostrar":
                    int i = 0;
                    System.out.print("[ ");
                    while(i < lista.size()){
                        System.out.print(lista.get(i) + " ");
                        i++;
                    }
                    System.out.println(" ]");
                    break;
                default:
                    System.out.println("Digite um comando valido com as letras em minusculo");
                    break;
            }
        }

        /*System.out.println("Hello world!");
        Scanner reader = new Scanner(System.in);
        String line;
        while(true){
            System.out.println("\nO que voce quer fazer:");
            System.out.println("1. iniciar");
            System.out.println("2. opcoes");
            System.out.println("3. sair");
            line = reader.nextLine();
            String options[] = line.split(" ");
            switch (options[0]) {
                case "iniciar":
                    System.out.println("Você quer iniciar a aplicacao");
                    break;
                case "opcoes":
                    System.out.println("Você quer configurar a aplicacao");
                    break;
                case "sair":
                    System.out.println("Você quer sair da aplicacao");
                    break;
                default:
                    System.out.println("Digite uma opcao valida");
                    break;
            }
        }
        */
    }
}
