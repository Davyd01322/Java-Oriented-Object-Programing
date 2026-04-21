enum Label {
    GIVE, TAKE, PLUS
}

public class Operation {
    private int id;
    private String name;
    private Label label;
    private int value;

    Operation(int id, String name, Label label, int value) {
        this.id = id;
        this.name = name;
        this.label = label;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Label getLabel() {
        return label;
    }

    public int getValue(){
        return value;
    }

    public String toString() {
        String text = "";

        text += String.format("- id:%d %s:%d\n", this.id, this.name, this.value);

        return text;
    }
}
