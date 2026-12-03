public class Caballero extends Guerrero {
    // Atributos propios
    private String tipoEscudo;

    // Constructor
    public Caballero(String codigo, String nombre, String dato, int nivel, String tipoEscudo) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre, dato, nivel);
        this.tipoEscudo = tipoEscudo;
    }

    // Getter
    public String getTipoEscudo() { return this.tipoEscudo; }

    // Calcular el poder utilizando el metodo de la clase padre
    @Override
    public int calcularPoder() {
        return super.calcularPoder() + 10;
    }

    // Mostrar los datos heredados y los propios
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Tipo de escudo: ").append(this.tipoEscudo).append("\n");
        return sb.toString();
    }
}
