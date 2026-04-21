import java.util.*;

class Person { //todo
    private String name;
    private int age;
    
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    
    public String getName() { //todo
        return name;
    }
    
    public int getAge() { //todo
        return age;
    }
    
    public String toString(){
        String text = getName() + ":" + getAge();
        return text;
    }
}

class Motorcycle { //todo
    private Person person; //agregacao
    private int power;
    private int time;
    
    //Inicia o atributo power, time com zero e person com null
    public Motorcycle(int power){
        this.power = power;
        this.time = 0;
        this.person = null;
    }
    
    public Motorcycle(){
        this.power = 1;
        this.time = 0;
        this.person = null;
    }
    
    public int getPower() { //todo
        return power;
    }
    
    public int getTime() { //todo
        return time;
    }
    
    public Person getPerson() { //todo
        return person;
    }
    
    //Comprar mais tempo
    public void buy(int time){
        if(time > 0){
            this.time += time;
        }
    }
    
    //Se estiver vazio, coloca a pessoa na moto e retorna true
    public boolean enter(Person person) { // todo
        boolean flag = false;
        if(getPerson() == null){
            this.person = person;
            flag = true;
        }
        else{
            System.out.println("fail: busy motorcycle");
        }
        return flag;
    }
    
    public Person leave() { // todo
        Person leaved = this.getPerson();
        if(getPerson() != null){
            this.person = null;
        }
        else{
            System.out.println("fail: empty motorcycle");
        }
        
        return leaved;
    }
    
    public void drive(int time){
        if(getPerson() != null && this.person.getAge() <= 10 && this.getTime() != 0){
            if(time > this.getTime()){
                System.out.println(String.format("fail: time finished after %d minutes",this.getTime()));
                this.time = 0;
            }
            else{
                this.time -= time;
            }
        }
        else{
            if(this.getTime() == 0){
                System.out.println("fail: buy time first");
            }
            else if(this.person.getAge() > 10){
                System.out.println("fail: too old to drive");
            }
        }
    }
    
    //buzinar
    public void honk(){
        String text = "P";
        for(int i = 0; i < getPower(); i++){
            text += "e";
        }
        text += "m";
        
        System.out.println(text);
    }
    
    public String toString(){
        String text = String.format("power:%d, time:%d, person:",getPower(), getTime());
        
        if(this.getPerson() == null){
            text += "(empty)";
        }
        else{
            text += "(" + this.person.toString() + ")";
        }
        
        return text;
    }
}

class Solver{
    static Shell sh = new Shell();
    static Motorcycle motoca  = new Motorcycle(1);
    public static void main(String[] args) {
    
        sh.setfn("init",   () -> motoca = new Motorcycle(toInt(sh.par(1))));
        sh.setfn("buy",    () -> motoca.buy(toInt(sh.par(1))));
        sh.setfn("enter",  () -> motoca.enter(new Person(sh.par(1), toInt(sh.par(2)))));
        sh.setfn("drive",  () -> motoca.drive(toInt(sh.par(1))));
        sh.setfn("leave",  () ->  {
            Person person = motoca.leave();
            if(person != null) {
                System.out.println(person.toString());
            }
        });
        sh.setfn("honk",   () -> motoca.honk());
        sh.setfn("show",   () -> System.out.println(motoca));
    
        sh.execute();
    }
    static int toInt(String s){
        return Integer.parseInt(s);
    }
}

class Shell {
    private Scanner scanner = new Scanner(System.in);
    private HashMap<String, Runnable> chain = new HashMap<>();
    private ArrayList<String> ui = new ArrayList<>();
    public Shell() {
        Locale.setDefault(new Locale("en", "US"));
    }
    public void setfn(String key, Runnable value) {
        chain.put(key, value);
    }
    public String par(int index) {
        return ui.get(index);
    }
    public void execute() {
        while(true) {
            ui.clear();
            String line = scanner.nextLine();
            Collections.addAll(ui, line.split(" "));
            System.out.println("$" + line);
            if(ui.get(0).equals("end")) {
                break;
            } else if (chain.containsKey(ui.get(0))) {
                chain.get(ui.get(0)).run();
            } else {
                System.out.println ("fail: comando invalido");
            }
        }
    }
    
}