import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Dueno dueno = new Dueno("Martín");

        Perro perro = new Perro("Rocco", 4, 25.0, "Norte");
        Caballo caballo = new Caballo("Tornado", 6, 450.0, "Pura Sangre");
        Gato gato = new Gato("Felix", 2, 4.5);
        Jabali jabali = new Jabali("Cacho", 3, 85.0, 12.5);
        Vibora vibora = new Vibora("Nagini", 1, 1.8, true);

        List<Animal> granja = new ArrayList<>();
        granja.add(perro);
        granja.add(caballo);
        granja.add(gato);
        granja.add(jabali);
        granja.add(vibora);

        System.out.println("=== SONIDOS Y TAREAS DE TODOS LOS ANIMALES ===");
        for (Animal animal : granja) {
            animal.hacerSonido();
            System.out.println("Peso antes de tarea (" + animal.getNombre() + "): " + animal.getPeso() + " kg");
            animal.realizarTareas();
            System.out.println("Peso después de tarea (" + animal.getNombre() + "): " + animal.getPeso() + " kg\n");
        }

        System.out.println("ALIMENTACIÓN");
        perro.comer("balanceado");
        gato.comer("atún", 150);
        System.out.println("Peso final de " + perro.getNombre() + ": " + perro.getPeso() + " kg");
        System.out.println("Peso final de " + gato.getNombre() + ": " + gato.getPeso() + " kg\n");

        System.out.println("REFUERZOS DE COMIDA (SOLO DOMESTICABLES) ===");
        dueno.adiestrar(perro, "galletita para perro");
        dueno.adiestrar(caballo, "zanahoria", 250);
        dueno.adiestrar(gato, "trozo de pollo", 40);

        System.out.println("\nJabalíes y víboras permanecen en su sector sin pasar por adiestramiento domesticable.");
    }
}