import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Animal perro = new Perro();
        Animal gato = new Gato();
        Animal vaca = new Vaca();

        ArrayList<Animal> lista = new ArrayList<>();
        lista.add(perro);
        lista.add(gato);
        lista.add(vaca);

        for (Animal animal : lista) {
            animal.hacerSonido();
        }
    }
    
}
