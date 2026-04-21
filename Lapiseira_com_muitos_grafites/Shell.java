import java.text.DecimalFormat;
import java.util.Scanner;
import java.util.ArrayList;

public class Shell {
    public static void main(String[] _args) {
        Pencil lapiseira = null;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String line = scanner.nextLine();
            String par[] = line.split(" ");
            System.out.println("$" + line);

            var cmd = par[0];
            if (cmd.equals("end")) {
                break;
            } else if (cmd.equals("show")) {
                System.out.println(lapiseira.toString());
            } else if (cmd.equals("init")) {
                float thickness = Float.parseFloat(par[1]);
                lapiseira = new Pencil(thickness);

                // var thickness = Double.parseDouble(par[1]);
            } else if (cmd.equals("insert")) {
                var thickness = Float.parseFloat(par[1]);
                var hardness = par[2];
                var size = Integer.parseInt(par[3]);

                Lead grafite = new Lead(thickness, hardness, size);
                lapiseira.insert(grafite);

                // var thickness = Double.parseDouble(par[1]);
                // var hardness = par[2];
                // var size = Integer.parseInt(par[3]);
            } else if (cmd.equals("remove")) {
                Lead aux = lapiseira.remove();
            } else if (cmd.equals("write")) {
                lapiseira.writePage();
            } else if (cmd.equals("pull")) {
                lapiseira.pull();
            } else {
                System.out.println("fail: comando invalido");
            }
        }

        scanner.close();
    }
}