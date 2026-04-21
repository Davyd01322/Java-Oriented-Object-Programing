public class TestaForma {
    public static void main(String[] args) {
        Forma frm = null;

        frm = new Circulo(2);

        System.out.println(frm.area());

        frm = new Retangulo(2, 3);

        System.out.println(frm.area());
    }
}