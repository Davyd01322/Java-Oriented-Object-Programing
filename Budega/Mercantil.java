import java.util.ArrayList;

public class Mercantil { 
    ArrayList<Pessoa> caixas = new ArrayList<Pessoa>();
    ArrayList<Pessoa> espera = new ArrayList<Pessoa>();
    
    Mercantil(int qtdCaixas){
        for(int i = 0; i < qtdCaixas; i++){
            caixas.add(null);
        }
    }

    public void chegar(Pessoa p){
        espera.add(p);
    }

    public boolean chamarNoCaixa(int indice){
        boolean flag = false;

        if((caixas.get(indice) == null) && (espera.size() != 0)){
            caixas.set(indice, espera.get(0));
            for(int i = 0; i < espera.size() - 1; i++){
                espera.set(i, espera.get(i+1));
            }
            espera.remove(espera.size() - 1);
            flag = true;
        }
        else{
            if(espera.size() == 0){
                System.out.println("fail: fila vazia");
            }
            if(caixas.get(indice) != null){
                System.out.println(String.format("O caixa %d está ocupado", indice));
            }
        }
        return flag;
    }

    public Pessoa finalizarAtendimento(int indice){
        Pessoa atendida = null;

        atendida = caixas.get(indice);
        caixas.set(indice, null);

        return atendida;
    }

    public String toString(){
        String text = "";
        Pessoa aux = null;

        for(int i = 0; i < caixas.size(); i++){
            text += String.format("|%d:",i);
            
            if(caixas.get(i) == null){
                text += "-----";
            }
            else{
                aux = caixas.get(i);
                text += aux.toString();
            }
        }
        text += "|\n";

        text += "Espera: [";
        for(int i = 0; i < espera.size(); i++){
            aux = espera.get(i);
            text += aux.toString();
            if(i != espera.size() - 1){
                text += ", ";
            }
        }
        text += ']';

        return text;
    }
}