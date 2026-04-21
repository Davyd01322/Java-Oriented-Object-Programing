import java.util.Iterator;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;
import java.util.Collection;

class Robo {
    String palavra;

    public Robo(String palavra) {
        this.palavra = palavra;
    }

    public Collection<String> palavrasValidas(){
        Set<String> validas = new TreeSet<>();
        int numIcog = 0;
        double anagram = 0; 
        int numA = 0;
        int numB = 0;
        char[] letters = this.palavra.toCharArray();
        ArrayList<Integer> posicao = new ArrayList<>();

        for(int i = 0; i < letters.length; i++){
            if(letters[i] == '?'){
                numIcog += 1;
                posicao.add(i);
            }
        }
        anagram = Math.pow(2, numIcog);
        numA = numIcog;

        for(int i = 0; i < anagram; i++){
            String num = String.format("%" + numIcog + "s", Integer.toBinaryString(i));
            char[] bin = new char[numIcog];
            
            for(int j = 0; j < numIcog; j++){
                if(num.charAt(j) == ' '){
                    bin[j] = '0';
                }
                else{
                    bin[j] = num.charAt(j);
                }
            }

            for(int j = 0; j < numIcog; j++){
                int index = posicao.get(j);
                if(bin[j] == '0'){
                    letters[index] = 'a';
                }
                else{
                    letters[index] = 'b';
                }
            }

            // Pegue o anagrama recém-criado
            String new_anagram = new String(letters);
                    
            // Se ele não contiver a sequência "aa", então salve-o guardando
            // em validas
            if(!new_anagram.contains("aa")){
                validas.add(new_anagram);
            }

            letters = this.palavra.toCharArray();
        }

        return validas;
    }
}

class Solver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Robo r = new Robo(s);

        for(var palavra : r.palavrasValidas()){
            System.out.println(palavra);
        }
    }   
}