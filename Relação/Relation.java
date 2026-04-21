import java.util.Set;
import java.util.HashSet;

public class Relation {
    private Set<Integer> domain = null;
    private Set<Pair> pares = new HashSet<>();

    Relation(Set<Integer> i){
        this.domain = i;
    }
    
    public void addPair(int a, int b) throws InvalidPairException{
        if(this.domain.contains(a)){
            if(this.domain.contains(b)){
                this.pares.add(new Pair(a,b));
            }
            else{
                throw new InvalidPairException(b);
            }
        }
        else{
            throw new InvalidPairException(a);
        }
    }

    public boolean hasPair(int a, int b){
        boolean flag = false;
        Pair p = new Pair(a, b);
        
        if(this.pares.contains(p)){
            flag = true;
        }
        
        return flag;
    }

    public void checkReflexive(){
        String text = "";
        boolean flag = true;

        for(Integer i : this.domain){
            if(hasPair(i,i) && flag){
                text += String.format("hasPair(%d,%d) = true\n", i, i);
            }
            else if (flag){
                flag = false;
                text += String.format("hasPair(%d,%d) = false\n", i, i);
            }
        }

        if(flag){
            text += "Relation is reflexive";
        }
        else{
            text += "Relation is not reflexive";
        }

        System.out.println(text);
    }

    public String isReflexive(){
        String text = "";
        boolean flag = true;

        for(Integer i : this.domain){
            if(hasPair(i,i) && flag){
                text += String.format("hasPair(%d,%d) = true\n", i, i);
            }
            else if (flag){
                flag = false;
                text += String.format("hasPair(%d,%d) = false\n", i, i);
            }
        }

        if(flag){
            text = "true";
        }
        else{
            text = "false";
        }

        return text;
    }

    public void checkSymmetric(){
        String text = "";
        boolean flag = true;

        for(Integer a : this.domain){
            for(Integer b : this.domain){
                if(this.hasPair(a,b) && flag){
                    if(this.hasPair(b,a)){
                        text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a, b, b, a);
                    }
                    else{
                        flag = false;
                        text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a, b, b, a);
                    }        
                }
                else if (flag){
                    if(this.hasPair(b,a)){
                        flag = false;
                        text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a, b, b, a);
                    }
                    else{
                        text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false\n", a, b, b, a);
                    }
                }
            }
        }

        if(flag){
            text += "Relation is symmetric";
        }
        else{
            text += "Relation is not symmetric";
        }

        System.out.println(text);
    }

    public String isSymmetric(){
        String text = "";
        boolean flag = true;

        for(Integer a : this.domain){
            for(Integer b : this.domain){
                if(this.hasPair(a,b) && flag){
                    if(this.hasPair(b,a)){
                        text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a, b, b, a);
                    }
                    else{
                        flag = false;
                        text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a, b, b, a);
                    }        
                }
                else if (flag){
                    if(this.hasPair(b,a)){
                        flag = false;
                        text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a, b, b, a);
                    }
                    else{
                        text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false\n", a, b, b, a);
                    }
                }
            }
        }

        if(flag){
            text = "true";
        }
        else{
            text = "false";
        }

        return text;
    }

    public void checkTransitive(){
        String text = "";
        boolean flag = true;

        for(Integer a : this.domain){
            for(Integer b : this.domain){
                for(Integer c : this.domain){
                    if(hasPair(a,b) && flag){
                        if(hasPair(b,c)){
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                flag = false;
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                        else{
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                    }
                    else if (flag){
                        if(hasPair(b,c)){
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                        else{
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                    }
                }
            }
        }

        if(flag){
            text += "Relation is transitive";
        }
        else{
            text += "Relation is not transitive";
        }

        System.out.println(text);
    }

    public String isTransitive(){
        String text = "";
        boolean flag = true;

        for(Integer a : this.domain){
            for(Integer b : this.domain){
                for(Integer c : this.domain){
                    if(hasPair(a,b) && flag){
                        if(hasPair(b,c)){
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                flag = false;
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                        else{
                            if(hasPair(a,b)){
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = true, hasPair(%d,%d) = false, hasPair(%d,%d) = false", a,b,b,c,a,c);
                            }
                        }
                    }
                    else if (flag){
                        if(hasPair(b,c)){
                            if(hasPair(a,c)){
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = true, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                        else{
                            if(hasPair(a,b)){
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false, hasPair(%d,%d) = true\n", a,b,b,c,a,c);
                            }
                            else{
                                text += String.format("hasPair(%d,%d) = false, hasPair(%d,%d) = false, hasPair(%d,%d) = false\n", a,b,b,c,a,c);
                            }
                        }
                    }
                }
            }
        }

        if(flag){
            text = "true";
        }
        else{
            text = "false";
        }

        return text;
    }

    public String toString(){
        String text = "";

        text += "domain : [";
        Object[] a = this.domain.toArray();
        for(int i = 0; i < a.length; i++){
            if(!(i == a.length - 1)){
                text += a[i] + ", ";
            }
            else{
                text += a[i];
            }
        }
        text += "], ";

        text += "pairs : {";

        Object[] p = this.pares.toArray();
        for(int i = 0; i < p.length; i++){
            if(!(i == p.length - 1)){
                text += p[i].toString();
                text += ",";
            }
            else{
                text += p[i].toString();
            }
        }
        text += "}";

        return text;
    }
}