public class Mago extends Personaje {
    // Atributos propios del mago
    private String hechizo;
    private int nivelMagia;

    // Constructor
    public Mago(String codigo, String nombre, String hechizo, int nivelMagia) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre);
        this.hechizo = hechizo;
        this.nivelMagia = nivelMagia;
    }
    // Getters
    public String getHechizo() { return this.hechizo; }
    public int getNivelPoder() { return this.nivelMagia; }

    @Override
    // Calcular el poder del mago
    public int calcularPoder() { return this.energia + this.nivelMagia * 2; }

    @Override
    // Mostrar los datos del personaje y los atributos propios
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Hechizo: ").append(this.hechizo).append("\n");
        sb.append("Nivel de magia: ").append(this.nivelMagia).append("\n");
        sb.append("Poder: ").append(this.calcularPoder()).append("\n");
        return sb.toString();
    }
}
