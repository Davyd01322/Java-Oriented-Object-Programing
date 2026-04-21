import java.lang.Comparable;

class Equipe implements Comparable<Equipe> {
    private String nome;
    private int totalPontos;
    private int totalVitorias;
    private int saldoGols;
    private int golsPro;

    Equipe(String nome, int totalPontos, int totalVitorias, int saldoGols, int golsPro) {
        this.nome = nome;
        this.totalPontos = totalPontos;
        this.totalVitorias = totalVitorias;
        this.saldoGols = saldoGols;
        this.golsPro = golsPro;
    }

    @Override
    public int compareTo(Equipe o) {
        int flag = 0;

        if (this.totalPontos > o.totalPontos) {
            flag = -1;
        }

        else if (this.totalPontos < o.totalPontos) {
            flag = 1;
        }

        else {
            if (this.totalVitorias > o.totalVitorias) {
                flag = -1;
            }

            else if (this.totalVitorias < o.totalVitorias) {
                flag = 1;
            } else {

                if (this.saldoGols > o.saldoGols) {
                    flag = -1;
                }

                else if (this.saldoGols < o.saldoGols) {
                    flag = 1;
                }

                else {
                    if (this.golsPro > o.golsPro) {
                        flag = -1;
                    }

                    else if (this.golsPro < o.golsPro) {
                        flag = 1;
                    }

                    else {
                        flag = 0;
                        System.out.println("Informações insuficientes");
                    }
                }
            }
        }

        return flag;
    }

    public String toString() {
        String text = "";

        text += String.format("Equipe [nome=%s, totalPontos=%d, totalVitorias=%d, saldoGols=%d, golsPro=%d]", this.nome,
                this.totalPontos, this.totalVitorias, this.saldoGols, this.golsPro);

        return text;
    }
}