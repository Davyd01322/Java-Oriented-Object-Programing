import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

class Conta {
    // Atributos de instância
    private String titular;
    private int numero;
    private double saldo;

    // Atributo da classe. Por que ela tem o mesmo valor para todas as instâncias
    // da classe, ou seja se eu alterar esse valor para uma instância todas as outras
    // classes também vão receber a mudança.
    private static int totalContas = 0;
    
    // Construtor
    public Conta(String titular){
        this.titular = titular;
        totalContas += 1;
        this.numero = totalContas - 1;
    }

    void deposita(double valor){
        this.saldo += valor;
    }

    // Metodo static é um metodo de classe. Esse tipo de método é acessível mesmo
    // que você não instâncie a classe
    static void deposita(Conta c, double valor){
        c.saldo += valor;
    }

    boolean saca(double valor){
        boolean flag = true;
        if(this.saldo < valor){
            flag = false;
            System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",this.saldo));
            this.saldo = 0;
        }
        else{
            this.saldo -= valor;
            if(this.saldo == 0){
                System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",valor));
            }
        }
        return flag;
    }

    static void saca(Conta c, double valor){
        if(c.saldo < valor){
            System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",c.saldo));
            c.saldo = 0;
        }
        else{
            c.saldo -= valor;
            if(c.saldo == 0){
                System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",valor));
            }
        }
    }

    boolean transfere(Conta c, double valor){
        boolean flag = true;

        if(this.saldo < valor){
            flag = false;
            System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",this.saldo));
            this.saldo = 0;
        }
        else{
            this.saldo -= valor;
            c.saldo += valor;
            if(this.saldo == 0){
                System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",valor));
            }
        }

        return flag;
    }

    static boolean transfere(Conta origem, Conta destino, double valor){
        boolean flag = true;

        if(origem.saldo < valor){
            flag = false;
            System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",origem.saldo));
            origem.saldo = 0;
        }
        else{
            origem.saldo -= valor;
            destino.saldo += valor;
            if(origem.saldo == 0){
                System.out.println(String.format("Conta ficou zerada após o saque %.2f reais",valor));
            }
        }

        return flag;
    }

    double getSaldo(){
        return this.saldo;
    }

    public String toString(){
        return String.format("Nro da conta: %d, Titular: %s, Saldo: %.2f", numero, titular, saldo);
    }
}

class Solver{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault ( Locale.US ) ;
        
        ArrayList<Conta> contas = new ArrayList<Conta>();

        while(true) {
            String line = scanner.nextLine();
            String ui[] = line.split(" ");
            System.out.println("$" + line);

            if(ui[0].equals("init")) {
                contas.add( new Conta( ui[1] ) );
            } else if(ui[0].equals("end")) {
                break;
            } else if(ui[0].equals("deposita")) {
                int nro = Integer.parseInt(ui[1] );
                double valor = Double.parseDouble(ui[2]);
                Conta.deposita( contas.get(nro),  valor); 
            }else if(ui[0].equals("saca")) {
                int nro = Integer.parseInt(ui[1] );
                double valor = Double.parseDouble(ui[2]);
                Conta.saca( contas.get(nro),  valor); 
            }else if(ui[0].equals("transfere")) {
                int origem = Integer.parseInt(ui[1] );
                int destino = Integer.parseInt(ui[2] );
                double valor = Double.parseDouble(ui[3]);
                Conta.transfere( contas.get(origem), contas.get(destino), valor); 
            } else if(ui[0].equals("show")) {
                int i = Integer.parseInt(ui[1] );
                System.out.println( contas.get(i) ); 
            } else{
                System.out.println("fail: comando invalido");
            }
        }
        scanner.close();
    }
}
