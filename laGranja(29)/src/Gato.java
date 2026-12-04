public class Gato extends Animal implements Domesticable {
    private int presasCazadas;

    public Gato(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.presasCazadas = 0;
    }

    public int getPresasCazadas() {
        return presasCazadas;
    }

    public void cazar() {
        this.presasCazadas++;
        System.out.println(getNombre() + " ha cazado una presa. Total de presas: " + presasCazadas);
        this.peso -= 0.1;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " maúlla: ¡Miau!");
    }

    @Override
    public void realizarTareas() {
        cazar();
    }

    @Override
    public void domesticar(String refuerzoComida) {
        System.out.println(getNombre() + " se acerca por el refuerzo de comida (" + refuerzoComida + ") durante el adiestramiento.");
        this.peso += 0.03;
    }
}