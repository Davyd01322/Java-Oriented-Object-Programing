import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Shell {

    public static void main(String[] a) {
        Estacionamento est = null;
        Veiculo e;
        while (true) {
            String line = scanner.nextLine();
            System.out.println("$" + line);

            var par = line.split(" ");
            var cmd = par[0];

            if (cmd.equals("end")) {
                break;
            }

            else if (cmd.equals("show")) {
                System.out.println(est.toString());
            }

            else if (cmd.equals("init")) {
                est = new Estacionamento();
            }

            else if (cmd.equals("estacionar")) {
                var veiculo = par[1];
                var id = par[2];

                if (veiculo.equals("Bike") || (veiculo.equals("bike"))) {
                    e = new Bike(id);
                }

                else if (veiculo.equals("Moto") || veiculo.equals("moto")) {
                    e = new Moto(id);
                }

                else if (veiculo.equals("Carro") || veiculo.equals("carro")) {
                    e = new Carro(id);
                }

                else {
                    e = new Bike(id);
                }

                est.estacionar(e);
            }

            else if (cmd.equals("pagar")) {
                // CHAME OS METODOS DE PAGAMENTO E SAIDA
                var veiculo = par[1];
                est.pagar(veiculo);
                est.sair(veiculo);
            }

            else if (cmd.equals("tempo")) {
                int tempo = Integer.parseInt(par[1]);
                est.passarTempo(tempo);
            }

            else {
                System.out.println("fail: comando inválido");
            }
        }
    }

    private static Scanner scanner = new Scanner(System.in);
}