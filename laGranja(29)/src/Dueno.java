public class Dueno {
    private String nombre;

    public Dueno(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void adiestrar(Domesticable animalDomesticable, String refuerzoComida) {
        System.out.println("El dueño " + nombre + " está adiestrando a un animal domesticable...");
        animalDomesticable.domesticar(refuerzoComida);
    }

    public void adiestrar(Domesticable animalDomesticable, String refuerzoComida, double gramos) {
        System.out.println("El dueño " + nombre + " adiestra con " + gramos + "g de " + refuerzoComida + "...");
        animalDomesticable.domesticar(refuerzoComida + " (" + gramos + "g)");
    }
}
