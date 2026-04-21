import java.util.Scanner;
import java.util.Locale;

class Jogo{
    private int numJogadores;
    private int [] armadilha;
    private int [] posicao;
    private boolean [] podeJogar;
    private int numArmadilha = 0;
    private int numCasas;
    private int prox;
    private boolean fimDoJogo = false;

    public Jogo(int numJogadores, int numCasas){
        this.numJogadores = numJogadores;
        this.numCasas = numCasas;

        this.posicao = new int[numJogadores];
        for(int i = 0; i < numJogadores; i++){
            this.posicao[i] = 0;
        }

        this.podeJogar = new boolean[numJogadores];
        for(int i = 0; i < numJogadores; i++){
            this.podeJogar[i] = true;
        }

        this.prox = 0;

        this.armadilha = new int[numCasas];
        for(int i = 0; i < numCasas; i++){
            this.armadilha[i] = 0;
        }

    }

    public int bounded(int index, int limit){
        int result = index;
        if(result < (limit - 1)){
            result += 1;
        }
        else{
            result = 0;
        }
        return result;
    }
    
    public void addArmadilha(int t){
       if(this.numArmadilha < 3){
            this.numArmadilha += 1;
            this.armadilha[t] = 1;
        }
    }
    
    public void addMove(int d1, int d2){
        int aux;
        if(this.fimDoJogo){
            System.out.println("O jogo acabou");
        }
        else{
            if(this.podeJogar[prox] == false){
                System.out.println(String.format("O jogador %d passa a vez", this.prox + 1));
                this.podeJogar[prox] = true;
                this.prox = bounded(this.prox, this.numJogadores);
                this.posicao[prox] += d1 + d2;
                System.out.println(String.format("O jogador %d vai para a casa %d", this.prox + 1, this.posicao[prox]));
            }
            else{
                this.posicao[prox] += d1 + d2;
                System.out.println(String.format("O jogador %d vai para a casa %d", this.prox + 1, this.posicao[prox]));
                
                if(this.posicao[prox] >= numCasas){
                    System.out.println(String.format("O jogador %d venceu o jogo",this.prox + 1));
                    this.fimDoJogo = true;
                }
                else{
                    if(this.armadilha[this.posicao[prox]] == 1){
                        this.podeJogar[prox] = false;
                        System.out.println(String.format("O jogador %d caiu em uma armadilha",this.prox + 1));
                    }
                }
            }
        }
        aux = bounded(this.prox, this.numJogadores);
        this.prox = aux;
    }

    public String toString(){
        String text = "";
        for(int i = 0; i < this.numJogadores; i++){
            text += String.format("PosJogador[%d] = %d\n", i + 1, this.posicao[i]);
        }
        return text;
    }
}

class Solver{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault ( Locale.US ) ;
        Jogo jogo = new Jogo(0,0);

        while(true) {
            String line = scanner.nextLine();
            String ui[] = line.split(" ");
            System.out.println("$" + line);
            if(ui[0].equals("init")) {
                jogo = new Jogo( Integer.parseInt( ui[1]),  Integer.parseInt( ui[2]) );
            } else if(ui[0].equals("end")) {
                break; 
            } else if(ui[0].equals("addArmadilha")) {
                jogo.addArmadilha( Integer.parseInt( ui[1]) ); 
            } else if(ui[0].equals("addMove")) {
                int d1 = Integer.parseInt( ui[1]);
                int d2 = Integer.parseInt( ui[2]);
                jogo.addMove(d1, d2);
            } else if(ui[0].equals("show")) {
                System.out.println(jogo);
            }else{
                System.out.println("fail: comando invalido");
            }
        }
        scanner.close();
    }
}