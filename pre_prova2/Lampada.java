public class Lampada implements Controlavel {
    private boolean state;

    Lampada() {
        this.state = false;
    }

    public boolean getState() {
        return state;
    }

    public void ligar() {
        this.state = true;
        System.out.println("Lampada está ligada");
    }

    public void desligar() {
        this.state = false;
        System.out.println("Lampada está desligada");
    }
}