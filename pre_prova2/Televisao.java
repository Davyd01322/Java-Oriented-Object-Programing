public class Televisao implements Controlavel {
    private boolean state;

    Televisao() {
        this.state = false;
    }

    public boolean getState() {
        return state;
    }

    public void ligar() {
        this.state = true;
        System.out.println("Televisão está ligada");
    }

    public void desligar() {
        this.state = false;
        System.out.println("Televisão está desligada");
    }
}