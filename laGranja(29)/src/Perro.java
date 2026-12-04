public class Perro extends Animal implements Domesticable {
    private String sectorPastoreo;

    public Perro(String nombre, int edad, double peso, String sectorPastoreo) {
        super(nombre, edad, peso);
        this.sectorPastoreo = sectorPastoreo;
    }

    public String getSectorPastoreo() {
        return sectorPastoreo;
    }

    public void ladrar() {
        System.out.println(getNombre() + " ladra: ¡Guau, guau!");
    }

    public void pastorear() {
        System.out.println(getNombre() + " está pastoreando en el sector " + sectorPastoreo + ".");
        this.peso -= 0.3;
    }

    @Override
    public void hacerSonido() {
        ladrar();
    }

    @Override
    public void realizarTareas() {
        pastorear();
    }

    @Override
    public void domesticar(String refuerzoComida) {
        System.out.println(getNombre() + " responde al adiestramiento con refuerzo de comida: " + refuerzoComida + ".");
        this.peso += 0.05;
    }
}