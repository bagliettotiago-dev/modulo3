public class Vibora extends Animal {
    private boolean venenosa;

    public Vibora(String nombre, int edad, double peso, boolean venenosa) {
        super(nombre, edad, peso);
        this.venenosa = venenosa;
    }

    public boolean isVenenosa() {
        return venenosa;
    }

    public void reptar() {
        System.out.println(getNombre() + (venenosa ? " (venenosa)" : " (no venenosa)") + " está reptando por el sector.");
        this.peso -= 0.05;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + "sisea");
    }

    @Override
    public void realizarTareas() {
        reptar();
    }
}
