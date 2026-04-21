import java.util.Scanner;

public class Screen {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        String line = reader.nextLine();
        String[] words = new String[4];
        words = line.split(" ");
        String comando = words[0];

        if (comando.equals("saltar")) {
            int aux = Integer.parseInt(words[1]);
            for (int i = 0; i < aux; i++) {
                System.out.println("");
            }
        }

        else if (comando.equals("escrever")) {
            int aux = Integer.parseInt(words[2]);
            for (int i = 0; i < aux; i++) {
                System.out.print(words[1]);
            }
        }

        else {
            System.out.println("Comando invalido");
        }

        reader.close();
    }
}