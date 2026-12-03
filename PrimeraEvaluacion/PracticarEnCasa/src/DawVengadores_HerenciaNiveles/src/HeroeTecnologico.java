public class HeroeTecnologico extends Superheroe {
    // Atributos propios del heroe tecnologico
    private String armadura;
    private int nivelTecnologia;

    // Constructor
    public HeroeTecnologico(String codigo, String nombre, String armadura, int nivelTecnologia) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre);
        this.armadura = armadura;
        this.nivelTecnologia = nivelTecnologia;
    }
    // Getters
    public String getArmadura() { return this.armadura; }
    public int getNivelTecnologia() { return this.nivelTecnologia; }

    @Override
    // Calcular el poder del heroe tecnologico
    public int calcularPoder() { return this.energia + this.nivelTecnologia; }

    @Override
    // Mostrar los datos del heroe y los atributos propios
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Armadura: ").append(this.armadura).append("\n");
        sb.append("Nivel de tecnologia: ").append(this.nivelTecnologia).append("\n");
        sb.append("Poder: ").append(this.calcularPoder()).append("\n");
        return sb.toString();
    }
}
