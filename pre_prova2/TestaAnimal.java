public class TestaAnimal {
    public static void main(String[] args) {
        Animal[] anml = new Animal[3];

        anml[0] = new Gato();
        anml[1] = new Cachorro();
        anml[2] = new Vaca();

        for(Animal f : anml){
            f.emitirSom();
        }

    }
}