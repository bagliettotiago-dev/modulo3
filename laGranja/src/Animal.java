public class Animal {
    private final String nombre;
    private int edad;
    protected double peso;

    public Animal(String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public void hacerSonido() {
        System.out.println(nombre + "Hace un sonido");
    }

    public void comer(String alimento) {
        System.out.println(nombre + " come " + alimento + ".");
        this.peso += 0.2;
    }

    public void comer(String alimento, double cantidadGramos) {
        System.out.println(nombre + " esta comiendo " + cantidadGramos + "g de " + alimento + ".");
        this.peso += (cantidadGramos / 1000.0);
    }
}
}
