public class HeroeBlindado extends HeroeTecnologico {
    // Atributos propios
    private String modeloEscudo;

    // Constructor
    public HeroeBlindado(String codigo, String nombre, String dato, int nivel, String modeloEscudo) {
        // Llamamos al constructor de la clase padre
        super(codigo, nombre, dato, nivel);
        this.modeloEscudo = modeloEscudo;
    }

    // Getter
    public String getModeloEscudo() { return this.modeloEscudo; }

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
        sb.append("Modelo de escudo: ").append(this.modeloEscudo).append("\n");
        return sb.toString();
    }
}
