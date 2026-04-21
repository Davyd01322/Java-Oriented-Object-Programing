import java.util.ArrayList;
import java.util.List;

public class Client {
    private String codename;
    private int limite;
    private List<Transaction> operations = new ArrayList<>();
    private int balance;

    public Client(String name, int limite){
        this.codename = name;
        this.limite = limite;
        this.balance = 0;
    }

    public String getName(){
        return codename;
    }

    public int getLimite(){
        return limite;
    }

    public List<Transaction> getOperations(){
        return operations;
    } 

    public void addOperation(String name, Label label, int value){
        switch(label){
            case GIVE:
                this.balance += value;
                this.operations.add(new Transaction(this.operations.size(), name, label, value));
                break;
            case TAKE:
                this.balance -= value;
                this.operations.add(new Transaction(this.operations.size(), name, label, -value));
                break;
            default:
        }
    }

    public int getBalance(){
        return balance;
    }

    @Override
    public String toString(){
        String text = "";

        text += String.format("- %s:%d/%d\n", this.getName(), this.getBalance(), this.limite);

        return text;
    }
}