import java.util.Map;
import java.util.TreeMap;

public class Agiota {
    private int balance;
    private int nextTrid;
    Map<String, Client> repCli;
    Map<Integer, Transaction> repTr; 
    
    Agiota(int balance){
        this.balance = balance;
        this.nextTrid = 0;
        this.repCli = new TreeMap<>();
        this.repTr = new TreeMap<>();
    }

    private int searchClient(String name){
        int ret = -1;
        
        if(this.repCli.containsKey(name)){
            for(Map.Entry<Integer, Transaction> entry : this.repTr.entrySet()){
                if(entry.getValue().getName().equals(name)){
                    ret = entry.getKey();
                }         
            }
        }

        return ret;
    }

    private void pushOperations(Client client, String name, Label label, int value){
        switch (label) {
            case GIVE:
                this.repCli.get(name).addOperation(name, label, value);
                this.repTr.put(this.nextTrid, new Transaction(this.nextTrid, name, label, value));
                this.balance -= value;
                break;
            case TAKE:
                this.repCli.get(name).addOperation(name, label, value);
                this.repTr.put(this.nextTrid, new Transaction(this.nextTrid, name, label, -value));
                this.balance += value;
                break;
            default:
                break;
        }
        this.nextTrid += 1;
    }

    public Client getClient(String name){
        Client cl = this.repCli.get(name);
        return cl;
    }

    public void addClient(String name, int limite){
        if(this.repCli.containsKey(name)){
            System.out.println("fail: cliente ja existe");
        }
        else{
            this.repCli.put(name, new Client(name, limite));
        }
    }

    public void give(String name, int value){
        if(this.repCli.containsKey(name)){
            if(this.balance > value){
                if(this.repCli.get(name).getLimite() - this.repCli.get(name).getBalance() > value){
                    this.pushOperations(this.getClient(name), name, Label.GIVE, value);
                }
                else{
                    System.out.println("fail: limite excedido");
                }
            }
            else{
                System.out.println("fail: fundos insuficientes");
            }
        }
        else{
            System.out.println("fail: cliente nao existe");
        }
    }

    public void take(String name, int value){
        if(this.repCli.containsKey(name)){
            if(this.repCli.get(name).getBalance() > value){
                this.pushOperations(this.getClient(name), name, Label.TAKE, value);
            }
            else{
                System.out.println("fail: valor maior que a divida");
            }
        }
        else{
            System.out.println("fail: cliente nao existe");
        }
    }

    public void kill(String name){
        while(this.searchClient(name) >= 0){
            this.repTr.remove(this.searchClient(name));
        }
        this.repCli.remove(name);
    }

    @Override
    public String toString(){
        String text = "";

        text += "clients:\n";
        for(String name: this.repCli.keySet()){
            text += this.repCli.get(name).toString();
        }

        text += "transactions:\n";
        for(Integer i : this.repTr.keySet()){
            text += this.repTr.get(i).toString();
        }

        text += String.format("balance: %d", this.balance); 

        return text;
    }
}
