public class TestaAparelho {
    public static void main(String[] args) {
        Controlavel cntrl = null;

        cntrl = new Televisao();
        cntrl.ligar();
        cntrl = new Lampada();
        cntrl.ligar();
        cntrl = new Ventilador();
        cntrl.ligar();
    }
}