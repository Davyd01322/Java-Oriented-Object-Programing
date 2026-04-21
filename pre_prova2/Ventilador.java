public class Ventilador implements Controlavel {
    private boolean state;

    Ventilador() {
        this.state = false;
    }

    public boolean getState() {
        return state;
    }

    public void ligar() {
        this.state = true;
        System.out.println("Ventilador está ligada");
    }

    public void desligar() {
        this.state = false;
        System.out.println("Ventilador está desligada");
    }
}