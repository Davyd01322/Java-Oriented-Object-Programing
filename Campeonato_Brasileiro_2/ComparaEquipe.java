import java.util.Comparator;

class ComparaEquipe implements Comparator<Equipe> {
    public int compare(Equipe t1, Equipe t2) {
        int flag = 0;

        if (t1.getTotalPontos() > t2.getTotalPontos()) {
            flag = -1;
        }

        else if (t1.getTotalPontos() < t2.getTotalPontos()) {
            flag = 1;
        }

        else {
            if (t1.getTotalVitorias() > t2.getTotalVitorias()) {
                flag = -1;
            }

            else if (t1.getTotalVitorias() < t2.getTotalVitorias()) {
                flag = 1;
            } else {

                if (t1.getSaldoGols() > t2.getSaldoGols()) {
                    flag = -1;
                }

                else if (t1.getSaldoGols() < t2.getSaldoGols()) {
                    flag = 1;
                }

                else {
                    if (t1.getGolsPro() > t2.getGolsPro()) {
                        flag = -1;
                    }

                    else if (t1.getGolsPro() < t2.getGolsPro()) {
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
}
