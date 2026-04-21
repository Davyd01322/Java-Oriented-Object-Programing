import java.util.ArrayList;
import java.util.Map;

public class Agiota {
    private ArrayList<Client> alive_list = null;
    private ArrayList<Client> death_list = null;
    private ArrayList<Operation> alive_oper = null;
    private ArrayList<Operation> death_oper = null;
    private int nextOpId;
    private int balance;

    Agiota(int balance) {
        this.alive_list = new ArrayList<Client>();
        this.death_list = new ArrayList<Client>();
        this.alive_oper = new ArrayList<Operation>();
        this.death_oper = new ArrayList<Operation>();
        this.nextOpId = 0;
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    private int searchClient(String name) {
        int index = 0;

        for (int i = 0; i < this.alive_list.size(); i++) {
            if (this.alive_list.get(i).getName().equals(name)) {
                index = i;
            }
        }

        return index;
    }

    public Client getClient(String name) {
        int index = this.searchClient(name);
        return this.alive_list.get(index);
    }

    private void pushOperation(Client cliente, String name, Label label, int value) {
        if (this.getClient(name) == cliente) {
            this.alive_oper.add(new Operation(nextOpId, name, label, value));
        }
    }

    public void addClient(String name, int limite) {
        boolean flag = false;

        for (int i = 0; i < this.alive_list.size(); i++) {
            if (this.alive_list.get(i).getName().equals(name)) {
                flag = true;
            }
        }

        if (flag) {
            System.out.println("fail: cliente ja existe");
        } else {
            this.alive_list.add(new Client(name, limite));
        }
    }

    public void give(String name, int value) {
        if (this.getClient(name).getName().equals(name)) {
            if (this.getBalance() - value >= 0) {
                if (this.getClient(name).getBalance() + value <= this.getClient(name).getLimite()) {
                    this.getClient(name).addOperations(name, Label.GIVE, value);
                    this.pushOperation(this.getClient(name), name, Label.GIVE, value);
                    this.balance -= value;
                    this.nextOpId += 1;
                } else {
                    System.out.println("fail: limite excedido");
                }
            } else {
                System.out.println("fail: fundos insuficientes");
            }
        } else {
            System.out.println("fail: cliente nao existe");
        }
    }

    public void take(String name, int value) {
        if (this.getClient(name).getName().equals(name)) {
            if (this.getClient(name).getBalance() > value) {
                this.getClient(name).addOperations(name, Label.TAKE, value);
                this.pushOperation(this.getClient(name), name, Label.GIVE, -value);
                this.balance += value;
                this.nextOpId += 1;
            } else {
                System.out.println("fail: valor maior que a divida");
            }
        } else {
            System.out.println("fail: cliente nao existe");
        }
    }

    public void kill(String name) {
        Client c = this.getClient(name);

        this.alive_list.remove(c);
        this.death_list.add(c);

        for (int i = 0; i < this.alive_oper.size(); i++) {
            if (this.alive_oper.get(i).getName().equals(c.getName())) {
                this.death_oper.add(this.alive_oper.get(i));
            }
        }

        for (int i = 0; i < this.death_oper.size(); i++) {
            this.alive_oper.remove(this.death_oper.get(i));
        }
    }

    public String toString() {
        ArrayList<String> ordenated = new ArrayList<>();
        String aux;
        int index = 0;
        String text = "";

        text += "clients:\n";
        for (int i = 0; i < this.alive_list.size(); i++) {
            ordenated.add(this.alive_list.get(i).toString());
        }
        for (int i = 0; i < ordenated.size(); i++) {
            aux = ordenated.get(i);
            for (int j = i; j < ordenated.size(); j++) {
                if (ordenated.get(j).compareTo(aux) < 0) {
                    aux = ordenated.get(j);
                    index = j;
                }
            }
            ordenated.set(index, ordenated.get(i));
            ordenated.set(i, aux);
        }

        for (int i = 0; i < ordenated.size(); i++) {
            text += ordenated.get(i);
        }

        text += "transactions:\n";
        for (int i = 0; i < this.alive_oper.size(); i++) {
            text += this.alive_oper.get(i).toString();
        }

        text += String.format("balance: %d", this.balance);

        return text;
    }
}
