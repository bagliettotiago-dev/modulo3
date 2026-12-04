public class Jabali extends Animal {
    private double longitudColmillosCm;

    public Jabali(String nombre, int edad, double peso, double longitudColmillosCm) {
        super(nombre, edad, peso);
        this.longitudColmillosCm = longitudColmillosCm;
    }

    public double getLongitudColmillosCm() {
        return longitudColmillosCm;
    }

    public void hozar() {
        System.out.println(getNombre() + " (colmillos de " + longitudColmillosCm + " cm) está hozando la tierra.");
        this.peso -= 0.4;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " gruñe con fuerza.");
    }

    @Override
    public void realizarTareas() {
        hozar();
    }
}
