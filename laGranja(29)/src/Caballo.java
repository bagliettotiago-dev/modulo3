public class Caballo extends Animal implements Domesticable {
    private String raza;

    public Caballo(String nombre, int edad, double peso, String raza) {
        super(nombre, edad, peso);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void cabalgar() {
        System.out.println(getNombre() + " (" + raza + ") está cabalgando.");
        this.peso -= 0.5;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " relincha: ¡Hiii!");
    }

    @Override
    public void realizarTareas() {
        cabalgar();
    }

    @Override
    public void domesticar(String refuerzoComida) {
        System.out.println(getNombre() + " se deja domesticar tranquilamente recibiendo " + refuerzoComida + ".");
        this.peso += 0.1;
    }
}