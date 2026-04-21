import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

class ComputaSequencia{
    private ArrayList<Integer> lista = new ArrayList<Integer>();
    
    public void cadastra(int valor){
        if(valor != 0){
            lista.add(valor);
        }
        else{
            lista.remove(lista.size() - 1);
        }
    }

    public int computa(){
        int result = 0;
        int i = 0;
        
        while(i < lista.size()){
            result += lista.get(i);
            i++;
        }
        
        return result;
    }

    public String toString(){
        String text = "";
        int i = 0;
        for(; i < lista.size(); i++){
            if(i == 0){
                text += text.format("valores = [%d", lista.get(i));
            }
            else{
                text += text.format(", %d",lista.get(i));
            }
        }
        text += "]";

        return text;
    }
}

class Solver{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ComputaSequencia sequencia = new ComputaSequencia();

        while(true) {
            String line = scanner.nextLine();
            String ui[] = line.split(" ");
            System.out.println("$" + line);
            if(ui[0].equals("end")) {
                break; 
            } else if(ui[0].equals("cadastra")) {
                sequencia.cadastra( Integer.parseInt( ui[1]) );
            } else if(ui[0].equals("computa")) {
                System.out.println( sequencia.computa() ); 
            } else if(ui[0].equals("show")) {
                System.out.println( sequencia );
            }else{
                System.out.println("fail: comando invalido");
            }
        }
        scanner.close();
    }
}
