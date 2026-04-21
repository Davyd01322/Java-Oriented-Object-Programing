import java.util.Scanner;
import java.text.*;

class Car{
    public int pass;    // Passageiros
    public int passMax; // limite de Passageiros
    public int gas;     // tanque
    public int gasMax;  // limite do tanque
    public int km;      // quantidade de quilometragem
    
    public Car(){
        this.pass = 0;
        this.gas = 0;
        this.km = 0;
        this.passMax = 2;
        this.gasMax = 100;
    }

    public String toString(){
        return "pass: " + this.pass + ", gas: " + this.gas + ", km: " + this.km; 
    }

    public void enter(){
        if(this.pass < this.passMax){
            this.pass++;
        }
        else{
            System.out.println("fail: limite de pessoas atingido");
        }
    }

    public void leave(){
        if(this.pass > 0){
            this.pass--;
        }
        else{
            System.out.println("fail: nao ha ninguem no carro");
        }
    }

    public void fuel(int gas){
        if(this.gas + gas <= this.gasMax){
            this.gas += gas;
        }
        else{
            this.gas = this.gasMax;
        }
    }

    public void drive (int km){
        if(this.pass > 0){
            if(this.gas >= km){
                this.gas -= km;
                this.km += km;
            }
            else{
                if(this.gas > 0){
                    this.km = this.km + this.gas;
                    System.out.println("fail: tanque vazio apos andar " + this.gas + " km");
                    this.gas = 0;
                }
                else{
                    System.out.println("fail: tanque vazio");
                }
            }
        }
        else{
            System.out.println("fail: nao ha ninguem no carro");
        }
    }
    
};

class Solver{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car car = new Car();

        while(true) {
            String line = scanner.nextLine();
            String ui[] = line.split(" ");
            System.out.println("$" + line);

            if(ui[0].equals("end")) {
                break;
            } 
            else if(ui[0].equals("enter")){
                car.enter();
            } 
            else if(ui[0].equals("leave")){
                car.leave();
            } 
            else if(ui[0].equals("show")){
                System.out.println(car.toString());
            } 
            else if(ui[0].equals("drive")){//km
                car.drive(Integer.parseInt(ui[1]));
            } 
            else if(ui[0].equals("fuel")){//gas
                car.fuel(Integer.parseInt(ui[1]));
            } 
            else{
                System.out.println("fail: comando invalido");
            }
        }
        scanner.close();
    }
}