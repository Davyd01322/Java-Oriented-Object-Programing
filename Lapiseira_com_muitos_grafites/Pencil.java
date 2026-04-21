import java.util.ArrayList;

public class Pencil {
    private float thickness;
    private Lead tip;
    private ArrayList<Lead> barrel;

    Pencil(float thickness) {
        this.thickness = thickness;
        this.tip = null;
        this.barrel = new ArrayList<Lead>();
    }

    public boolean insert(Lead lead) {
        boolean flag = false;

        if ((this.tip == null) && (lead.getThickness() == this.thickness)) {
            this.barrel.add(lead);
            flag = true;
        } else {
            if (lead.getThickness() == this.thickness) {
                this.barrel.add(lead);
                flag = true;
            } else {
                System.out.println("fail: calibre incompatível");
            }
        }

        return flag;
    }

    public Lead remove() {
        Lead aux = null;

        if (this.tip != null) {
            aux = this.tip;
            this.tip = null;
        }

        return aux;
    }

    public boolean pull() {
        boolean flag = false;

        if (this.tip == null) {
            this.tip = this.barrel.get(0);

            for (int i = 0; i < this.barrel.size() - 1; i++) {
                this.barrel.set(i, this.barrel.get(i + 1));
            }
            this.barrel.remove(this.barrel.size() - 1);
            flag = true;
        } else {
            System.out.println("fail: ja existe grafite no bico");
        }

        return flag;
    }

    public void writePage() {
        if (this.tip == null) {
            System.out.println("fail: nao existe grafite no bico");
        } else {
            if (this.tip.getSize() > 10) {
                if (this.tip.getSize() - this.tip.usagePerSheet() >= 10) {
                    this.tip.setSize(this.tip.getSize() - this.tip.usagePerSheet());
                } else {
                    this.tip.setSize(10);
                    System.out.println("fail: folha incompleta");
                }
            } else {
                System.out.println("fail: tamanho insuficiente");
            }
        }
    }

    public String toString() {
        String text = "";

        text += String.format("calibre: %.1f, bico: [", this.thickness);
        if (this.tip != null) {
            text += this.tip.toString();
        }
        text += "], tambor: <";

        if (this.barrel != null) {
            for (int i = 0; i < this.barrel.size(); i++) {
                text += '[';
                Lead aux = this.barrel.get(i);
                text += aux.toString();
                text += ']';
            }
        }
        text += '>';

        return text;
    }
}