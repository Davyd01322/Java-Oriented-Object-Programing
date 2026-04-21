class Equipe {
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

    public String getNome() {
        return nome;
    }

    public int getTotalPontos() {
        return totalPontos;
    }

    public int getTotalVitorias() {
        return totalVitorias;
    }

    public int getSaldoGols() {
        return saldoGols;
    }

    public int getGolsPro() {
        return golsPro;
    }

    public String toString() {
        String text = "";

        text += String.format("Equipe [nome=%s, totalPontos=%d, totalVitorias=%d, saldoGols=%d, golsPro=%d]", this.nome,
                this.totalPontos, this.totalVitorias, this.saldoGols, this.golsPro);

        return text;
    }
}
