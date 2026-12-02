public class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("Rocco", 4, 25.0, "Norte");
        Caballo caballo = new Caballo("Tornado", 6, 450.0, "Pura Sangre");
        Gato gato = new Gato("Felix", 2, 4.5);

        System.out.println("SONIDOS: ");
        perro.hacerSonido();
        caballo.hacerSonido();
        gato.hacerSonido();

        System.out.println("ALIMENTACIÓN: ");
        System.out.println("Peso inicial de " + perro.getNombre() + ": " + perro.getPeso() + " kg");
        perro.comer("balanceado");
        System.out.println("Nuevo peso: " + perro.getPeso() + " kg");

        gato.comer("atún", 150);
        System.out.println("Nuevo peso de " + gato.getNombre() + ": " + gato.getPeso() + " kg");

        System.out.println("TAREAS: ");
        perro.pastorear();
        caballo.cabalgar();
        gato.cazar();
    }
}