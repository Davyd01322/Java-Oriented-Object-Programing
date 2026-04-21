import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArrayList<Shape> lista = new ArrayList<Shape>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            String line = sc.nextLine();
            System.out.println("$" + line);
            String ui[] = line.split(" ");
            if (line.equals("end")) {
                break;
            } else if (ui[0].equals("circulo")) {
                double x = Double.parseDouble(ui[1]);
                double y = Double.parseDouble(ui[2]);
                double r = Double.parseDouble(ui[3]);
                Ponto2D pc = new Ponto2D(x, y);
                Shape e = new Circulo(pc, r);

                lista.add(e);
            } else if (ui[0].equals("retangulo")) {
                double x1 = Double.parseDouble(ui[1]);
                double y1 = Double.parseDouble(ui[2]);
                double x2 = Double.parseDouble(ui[3]);
                double y2 = Double.parseDouble(ui[4]);

                Ponto2D p1 = new Ponto2D(x1, y1);
                Ponto2D p2 = new Ponto2D(x2, y2);

                Shape e = new Retangulo(p1, p2);

                lista.add(e);
            } else if (ui[0].equals("area")) {
                double area_total = 0;

                for (int i = 0; i < lista.size(); i++) {
                    area_total += lista.get(i).area();
                }
                System.out.println(String.format("area total: %.2f", area_total));

            } else if (ui[0].equals("perimetro")) {// value value
                double perimetro_total = 0;

                for (int i = 0; i < lista.size(); i++) {
                    perimetro_total += lista.get(i).perimeter();
                }
                System.out.println(String.format("perimetro total: %.2f", perimetro_total));
            } else if (ui[0].equals("inside")) {// value value
                double x = Double.parseDouble(ui[1]);
                double y = Double.parseDouble(ui[2]);
                Ponto2D p = new Ponto2D(x, y);

                for (int i = 0; i < lista.size(); i++) {
                    System.out.println(lista.get(i).inside(p));
                }
            } else if (ui[0].equals("mostra")) {// value value
                System.out.println("Figura:");
                for (int i = 0; i < lista.size(); i++) {
                    System.out.println(lista.get(i).toString());
                }
            } else {
                System.out.println("fail: comando invalido");
            }
        }
        sc.close();

    }

}