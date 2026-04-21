public class Retangulo extends Forma {
    private double base;
    private double altura;

    Retangulo(double base, double altura) {
        this.altura = altura;
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double area() {
        return base * altura;
    }
}