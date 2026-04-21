import java.lang.Comparable;

class Equipe implements Comparable<Equipe> {
    private String nome;
    private int totalPontos;
    private int totalVitorias;
    private int saldoGols;
    private int golsPro;

    public Equipe(String nome, int pontos, int vitorias, int saldo, int gols){
        this.nome = nome;
        this.totalPontos = pontos;
        this.totalVitorias = vitorias;
        this.saldoGols = saldo;
        this.golsPro = gols;
    }

    @Override
    public int compareTo(Equipe outra){
        int cmp = Integer.compare(this.totalPontos, outra.totalPontos);
        int ret;

        if(cmp != 0){
            ret = cmp;
        }
        else{
            cmp = Integer.compare(this.totalVitorias, outra.totalVitorias);
            if(cmp != 0){
                ret = cmp;
            }
            else{
                cmp = Integer.compare(this.saldoGols, outra.saldoGols);
                if(cmp != 0){
                    ret = cmp;
                }
                else{
                    cmp = Integer.compare(this.golsPro, outra.golsPro);
                    if(cmp != 0){
                        ret = cmp;
                    }
                    else{
                        System.out.println("Informações insuficientes\n");
                        ret = 1;
                    }
                }
            }
        }
        return -ret;
    }

    @Override
    public String toString(){
        return String.format("Equipe [nome=%s, totalPontos=%d, totalVitorias=%d, saldoGols=%d, golsPro=%d]", this.nome, this.totalPontos, this.totalVitorias, this.saldoGols, this.golsPro);
    }
}
