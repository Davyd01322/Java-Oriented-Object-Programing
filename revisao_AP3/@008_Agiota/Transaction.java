enum Label{
    GIVE, TAKE, PLUS;

    public String toString(){
        String text = "";

        switch(this){
            case GIVE:
                text += "give";
                break;
            case TAKE:
                text += "take";
                break;
            case PLUS:
                text += "plus";
                break;
            default:
                break;
        }

        return text;
    }
}

public class Transaction {
    private int id;
    private String codename;
    private int value;
    private Label label;

    public Transaction(int id, String name, Label label, int value){
        this.id = id;
        this.codename = name;
        this.label = label;
        this.value = value;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return codename;
    }

    public Label getLabel(){
        return label;
    }

    @Override
    public String toString(){
        String text = "";

        text += String.format("- id:%d %s:%d\n",this.id, this.codename, this.value);

        return text;
    }

}
