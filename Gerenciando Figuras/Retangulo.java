public class Retangulo extends Shape {
    Ponto2D infEsq;
    Ponto2D subDir;

    Retangulo(Ponto2D esq, Ponto2D dir) {
        if (esq.get_x() < dir.get_x()) {
            this.infEsq = esq;
            this.subDir = dir;
        } else {
            this.infEsq = dir;
            this.subDir = esq;
        }
    }

    public double area() {
        double x_lenght = Math.abs(infEsq.get_x() - subDir.get_x());
        double y_length = Math.abs(infEsq.get_y() - subDir.get_y());
        double area = x_lenght * y_length;

        return area;
    }

    public double perimeter() {
        double x_lenght = Math.abs(infEsq.get_x() - subDir.get_x());
        double y_length = Math.abs(infEsq.get_y() - subDir.get_y());
        double perimeter = 2 * (x_lenght + y_length);

        return perimeter;
    }

    public boolean inside(Ponto2D p) {
        boolean result = false;

        if (p.get_x() <= this.subDir.get_x() && p.get_x() >= this.infEsq.get_x()) {
            if (p.get_y() <= this.subDir.get_y() && p.get_y() >= this.infEsq.get_y()) {
                result = true;
            }
        }

        return result;
    }

    public String toString() {
        String text = "";

        text += String.format("Retângulo com cantos (%.1f,%.1f) e (%.1f,%.1f)", this.infEsq.get_x(),
                this.infEsq.get_y(), this.subDir.get_x(), this.subDir.get_y());

        return text;
    }
}