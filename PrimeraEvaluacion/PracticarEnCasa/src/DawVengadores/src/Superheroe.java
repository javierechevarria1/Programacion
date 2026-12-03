import java.time.LocalDate;

public abstract class Superheroe {
    // Atributos comunes de los heroes, el codigo no puede cambiar nunca
    protected final String codigo;
    protected String nombre;
    protected int energia;
    protected LocalDate fechaAlta;
    // Constante de energia maxima
    public static final int ENERGIA_MAXIMA = 100;

    // Constructor
    public Superheroe(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.energia = ENERGIA_MAXIMA;
        this.fechaAlta = LocalDate.now();
    }

    // Getters
    public String getCodigo() { return this.codigo; }
    public String getNombre() { return this.nombre; }
    public int getEnergia() { return this.energia; }
    public LocalDate getFechaAlta() { return this.fechaAlta; }
    // Setter del nombre
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Entrenar y comprobar que no se supera la energia maxima
    public boolean entrenar(int cantidad) {
        if (cantidad > 0 && cantidad <= ENERGIA_MAXIMA - this.energia) {
            this.energia += cantidad;
            return true;
        }
        return false;
    }

    // Realizar una mision si tiene energia suficiente
    public boolean realizarMision(int cantidad) {
        if (cantidad > 0 && cantidad <= this.energia) {
            this.energia -= cantidad;
            return true;
        }
        return false;
    }

    // Metodo abstracto para calcular el poder de cada heroe
    public abstract int calcularPoder();

    // Devolver los datos del heroe en un String
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Codigo: ").append(this.codigo).append("\n");
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Energia: ").append(this.energia).append("\n");
        sb.append("Fecha de alta: ").append(this.fechaAlta).append("\n");
        return sb.toString();
    }
}
