class Perro extends Animal {
    private String sectorPastoreo;

    public Perro(String nombre, int edad, double peso, String sectorPastoreo) {
        super(nombre, edad, peso);
        this.sectorPastoreo = sectorPastoreo;
    }

    public String getSectorPastoreo() {
        return sectorPastoreo;
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: woof");
    }

    public void pastorear() {
        System.out.println(getNombre() + " esta pastoreando en el sector " + sectorPastoreo + ".");
        this.peso -= 0.3;
    }
}