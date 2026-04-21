public class Lead {
    private String hardness;
    private float thickness;
    private int size;

    Lead(float thickness, String hardness, int size) {
        this.thickness = thickness;
        this.hardness = hardness;
        this.size = size;
    }

    public int usagePerSheet() {
        int usage;

        switch (hardness) {
            case "6B":
                usage = 6;
                break;

            case "4B":
                usage = 4;
                break;

            case "2B":
                usage = 2;
                break;

            case "HB":
                usage = 1;
                break;

            default:
                usage = 1;
                break;
        }

        return usage;
    }

    public int getSize() {
        return size;
    }

    public float getThickness() {
        return thickness;
    }

    public String getHardness() {
        return hardness;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String toString() {
        String text = "";
        text += String.format("%.1f:%s:%d", this.thickness, this.hardness, this.size);
        return text;
    }
}