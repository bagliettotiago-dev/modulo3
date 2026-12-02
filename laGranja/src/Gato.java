public class Gato extends Animal {
    private int presasCazadas;

    public Gato(String nombre, int edad, double peso) {
        super(nombre, edad, peso);
        this.presasCazadas = 0;
    }

    public int getPresasCazadas() {
        return presasCazadas;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " Maulla: Miau ");
    }

    public void cazar() {
        this.presasCazadas++;
        System.out.println(getNombre() + " ha cazado una presa. Total de presas: " + presasCazadas);
        this.peso -= 0.1;
    }
}