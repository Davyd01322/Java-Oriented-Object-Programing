
import java.util.Scanner;

/* 
Veja a documentação da classe Scanner
https://docs.oracle.com/en/java/javase/18/docs/api/java.base/java/util/Scanner.html
*/

public class App {
    public static void main(String[] args) throws Exception {
        //cria um vetor com duas linhas e quatro colunas
        double nota[][] = new double [2][4];
        //cria um vetor de duas posições
        double media[] = new double[2];
        
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 2; i++){
            double soma = 0.0;
            for(int j = 0; j < 4; j++){
                System.out.println("Entre com nota " + (j+1) + " do aluno " + (i+1) + ":");
                nota[i][j] = sc.nextDouble();
                soma += nota[i][j];
            }
            media[i] = soma/4.0;
            System.out.println("Media do aluno " + (i+1) + " : " + media[i]);
        }



    }
}
