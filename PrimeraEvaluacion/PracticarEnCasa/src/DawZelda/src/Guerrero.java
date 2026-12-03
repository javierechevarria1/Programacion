public class Guerrero extends Personaje {
    // Atributos propios del guerrero
    private String arma;
    private int nivelFuerza;

    // Constructor
    public Guerrero(String codigo, String nombre, String arma, int nivelFuerza) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre);
        this.arma = arma;
        this.nivelFuerza = nivelFuerza;
    }
    // Getters
    public String getArma() { return this.arma; }
    public int getNivelTecnologia() { return this.nivelFuerza; }

    @Override
    // Calcular el poder del guerrero
    public int calcularPoder() { return this.energia + this.nivelFuerza; }

    @Override
    // Mostrar los datos del personaje y los atributos propios
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Arma: ").append(this.arma).append("\n");
        sb.append("Nivel de fuerza: ").append(this.nivelFuerza).append("\n");
        sb.append("Poder: ").append(this.calcularPoder()).append("\n");
        return sb.toString();
    }
}
