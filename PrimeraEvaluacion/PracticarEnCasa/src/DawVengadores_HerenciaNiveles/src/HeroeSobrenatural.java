public class HeroeSobrenatural extends Superheroe {
    // Atributos propios del heroe sobrenatural
    private String habilidad;
    private int nivelPoder;

    // Constructor
    public HeroeSobrenatural(String codigo, String nombre, String habilidad, int nivelPoder) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre);
        this.habilidad = habilidad;
        this.nivelPoder = nivelPoder;
    }
    // Getters
    public String getHabilidad() { return this.habilidad; }
    public int getNivelPoder() { return this.nivelPoder; }

    @Override
    // Calcular el poder del heroe sobrenatural
    public int calcularPoder() { return this.energia + this.nivelPoder * 2; }

    @Override
    // Mostrar los datos del heroe y los atributos propios
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Habilidad: ").append(this.habilidad).append("\n");
        sb.append("Nivel de poder: ").append(this.nivelPoder).append("\n");
        sb.append("Poder: ").append(this.calcularPoder()).append("\n");
        return sb.toString();
    }
}
