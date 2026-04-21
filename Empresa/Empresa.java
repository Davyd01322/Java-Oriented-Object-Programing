import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Empresa {
    ArrayList<Empregado> empregados = null;

    Empresa() {
        empregados = new ArrayList<Empregado>();
    }

    public void adicionaEmpregado(Empregado e) {
        this.empregados.add(e);
    }

    public void mostraEmpregado() {
        String text = "Empresa: \n";

        for (int i = 0; i < this.empregados.size(); i++) {
            text += this.empregados.get(i).toString();
            text += '\n';
        }

        System.out.print(text);
    }

    public double calculaFolha() {
        double folha = 0;
        double aux = 0;

        for (int i = 0; i < this.empregados.size(); i++) {
            aux = this.empregados.get(i).pagamento();
            folha += aux;
        }

        return folha;
    }
}