import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;


class MediaNotas{
    private ArrayList<Double> notas = new ArrayList<Double>();
    private double maior = -9999;
    private double menor = 9999;

    public void addNota(double nota){
        notas.add(nota);
        this.maiorNota();
        this.menorNota();
    }

    public void removeNota(int index){
        double aux = 0;
        int i = 0;

        if(index >= 0 && index < notas.size()){
            if(notas.get(index) == maior){
                aux = -9999;
                while(i < notas.size()){
                    if((notas.get(i) > aux) && (notas.get(i) != maior)){
                        aux = notas.get(i);
                    }
                    i++;
                }
                maior = aux;
            }
            else{
                if(notas.get(index) == menor){
                    i = 0;
                    aux = 9999;
                    while(i < notas.size()){
                        if((notas.get(i) < aux) && (notas.get(i) != menor)){
                            aux = notas.get(i);
                        }
                        i++;
                    } 
                }
                menor = aux;
            }
            notas.remove(index);
        }
        else{
            System.out.println("falha: indice invalido");
        }
    }

    public void mudaNota(int index, double valor){
        notas.set(index, valor);
    }

    public double maiorNota(){
        if(notas.size() == 0){
            System.out.println("falha: quantidade de notas insuficiente");
            maior = -1;
        }

        int i = 0;
        while(i < notas.size()){
            if(notas.get(i) > maior){
                maior = notas.get(i);
            }
            i++;
        }

        return maior;
    }

    public double menorNota(){
        if(notas.size() == 0){
            System.out.println("falha: quantidade de notas insuficiente");
            menor = 1000;
        }

        int i = 0;
        while(i < notas.size()){
            if(notas.get(i) < menor){
                menor = notas.get(i);
            }
            i++;
        }

        return menor;
    }

    double media(){
        double result = 0;
        double add = 0;
        int i = 0;
        
        while(i < notas.size()){
            add += notas.get(i);
            i++;
        }

        result = add / notas.size();
        return result;
    }

    void parametriza(){
        double aux = 0;
        int i = 0;

        while(i < notas.size()){
            aux = notas.get(i);
            aux = aux / maior;
            aux = aux * 10;
            notas.set(i,aux);
            i++;
        }
    }

    public String toString(){
        int i = 0;
        String text = "";

        if(notas.size() == 0){
            text = "[]";
        }
        else{
            while(i < notas.size()){
                if(i == 0){
                    text += "[" + String.format("%.2f",notas.get(i)) + ", ";
                }
                else{
                    if(i == notas.size() - 1){
                        text += String.format("%.2f",notas.get(i)) + "]";
                    }
                    else{
                        text += String.format("%.2f",notas.get(i)) + ", ";
                    }
                }
                i++;
            }
        }

        return text;
    }
}

class Solver{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MediaNotas m = new MediaNotas();

        while(true) {
            String line = scanner.nextLine();
            String ui[] = line.split(" ");
            System.out.println("$" + line);
            if(ui[0].equals("end")) {
                break; 
            } else if(ui[0].equals("addNota")) {
                m.addNota( Double.parseDouble( ui[1]) );
            } else if(ui[0].equals("removeNota")) {
                m.removeNota( Integer.parseInt( ui[1]) ); 
            } else if(ui[0].equals("maiorNota")) {
                System.out.println( m.maiorNota() );
            } else if(ui[0].equals("menorNota")) {
                System.out.println( m.menorNota() );
            } else if(ui[0].equals("media")) {
                System.out.printf( Locale.US, "%.2f\n",  m.media() );
            }else if(ui[0].equals("parametriza")) {
                m.parametriza(); 
            }else if(ui[0].equals("show")) {
                System.out.println( m );
            }else{
                System.out.println("fail: comando invalido");
            }
        }
        scanner.close();
    }
}
