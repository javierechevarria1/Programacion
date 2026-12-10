package Plantilla;

public abstract class ClasePadre {

    // Datos comunes a todos los objetos
    private final String codigo;
    private String nombre;
    private int cantidadDisponible;

    public ClasePadre(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        // Adaptar al enunciado: cantidad inicial
        this.cantidadDisponible = 100;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidadDisponible() {
        return this.cantidadDisponible;
    }

    // Adaptar al enunciado: condiciones y efecto de la operación
    public boolean realizarOperacion(int cantidad) {
        if (cantidad > 0 && cantidad <= this.cantidadDisponible) {
            this.cantidadDisponible -= cantidad;
            return true;
        }
        return false;
    }

    // Cada clase hija escribe su propio cálculo
    public abstract int calcular();

    public String mostrarDatos() {
        return "Código: " + this.codigo + "\n"
                + "Nombre: " + this.nombre + "\n"
                + "Cantidad disponible: " + this.cantidadDisponible + "\n";
    }
}