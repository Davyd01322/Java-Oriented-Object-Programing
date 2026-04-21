import java.util.ArrayList;
import java.util.List;

public class Client {
    private String name;
    private int limite;
    private ArrayList<Operation> operations = new ArrayList<>();

    Client(String name, int limite) {
        this.name = name;
        this.limite = limite;
    }

    public String toString() {
        String text = "";

        text += String.format("- %s:%d/%d\n", getName(), getBalance(), getLimite());

        return text;
    }

    public String getName() {
        return name;
    }

    public int getLimite() {
        return limite;
    }

    public int getBalance() {
        int balance;
        ArrayList op = this.getOperations();

        for (int i = 0; i < op.size(); i++) {
            balance += op.get(i).getValue();
        }

        return balance;
    }

    public ArrayList<Operation> getOperations() {
        return operations;
    }

    public void addOperations(String name, Label label, int value) {
        Operation o;

        if (label == Label.GIVE) {
            o = new Operation(getLimite(), name, label, value);
        } else if (label == Label.TAKE) {
            o = new Operation(getLimite(), name, label, -value);
        }
        this.operations.add(o);
    }
}