package Plantilla_HerenciaNiveles;

public abstract class ClasePadre {

    // Adaptar al enunciado: cantidad inicial
    public static final int CANTIDAD_INICIAL = 100;

    private final String codigo;
    private String nombre;
    private int cantidadDisponible;

    public ClasePadre(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidadDisponible = CANTIDAD_INICIAL;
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

    // Adaptar al enunciado: esta operación consume unidades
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