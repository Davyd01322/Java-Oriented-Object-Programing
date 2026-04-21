import java.util.ArrayList;

public class Estacionamento {
    ArrayList<Veiculo> veiculos;
    int horaAtual;

    Estacionamento() {
        veiculos = new ArrayList<Veiculo>();
        horaAtual = 0;
    }

    private Veiculo procurarVeiculo(String id) {
        Veiculo encontrado = null;
        for (int i = 0; i < veiculos.size(); i++) {
            if (veiculos.get(i).getId() == id) {
                encontrado = veiculos.get(i);
            }
        }
        return encontrado;
    }

    public void estacionar(Veiculo veiculo) {
        veiculo.setEntrada(this.horaAtual);
        this.veiculos.add(veiculo);
    }

    public void pagar(String id) {
        double pagamento = 0;
        int identifier = 0;

        for (int i = 0; i < veiculos.size(); i++) {
            if (veiculos.get(i).getId().equals(id)) {
                pagamento = veiculos.get(i).calcularValor(horaAtual);
                identifier = i;
            }
        }

        System.out.println(String.format("%s chegou %d saiu %d. Pagar R$ %.2f", this.veiculos.get(identifier).getTipo(),
                this.veiculos.get(identifier).getEntrada(), this.horaAtual, pagamento));
    }

    public void sair(String id) {
        for (int i = 0; i < veiculos.size(); i++) {
            if (veiculos.get(i).getId() == id) {
                veiculos.remove(i);
            }
        }
    }

    public void passarTempo(int tempo) {
        this.horaAtual += tempo;
    }

    public String toString() {
        String text = "";

        for (int i = 0; i < veiculos.size(); i++) {
            text += veiculos.get(i).toString();
            text += '\n';
        }
        text += String.format("Hora atual: %d", this.horaAtual);

        return text;
    }
}