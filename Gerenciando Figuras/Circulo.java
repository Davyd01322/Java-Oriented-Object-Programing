public class Circulo extends Shape {
    Ponto2D centro;
    double raio;

    Circulo(Ponto2D p, double raio) {
        this.centro = p;
        this.raio = raio;
    }

    public double area() {
        double area = Math.PI * Math.pow(raio, 2);
        return area;
    }

    public double perimeter() {
        double result;

        result = 2 * (Math.PI * this.raio);

        return result;
    }

    public boolean inside(Ponto2D p) {
        boolean result = false;
        double distance;
        double x_distance = Math.abs(this.centro.get_x() - p.get_x());
        double y_distance = Math.abs(this.centro.get_y() - p.get_y());

        distance = Math.sqrt(Math.pow(x_distance, 2) + Math.pow(y_distance, 2));

        if (distance <= this.raio) {
            result = true;
        }

        return result;
    }

    public String toString() {
        String text = "";

        text += String.format("Círculo com centro em (%.1f,%.1f) e raio %.1f", this.centro.get_x(), this.centro.get_y(),
                this.raio);

        return text;
    }
}