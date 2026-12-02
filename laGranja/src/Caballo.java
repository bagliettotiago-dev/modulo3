public class Caballo extends Animal {
    private String raza;

    public Caballo(String nombre, int edad, double peso, String raza) {
        super(nombre, edad, peso);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " Relincha ");
    }

    public void cabalgar() {
        System.out.println(getNombre() + " (" + raza + ") esta cabalgando.");
        this.peso -= 0.5;
    }
}