package Plantilla_HerenciaNiveles;

public class ClaseHija1 extends ClasePadre {

    // Adaptar al enunciado: datos propios del primer tipo
    private String detalle;
    private int valor;

    public ClaseHija1(String codigo, String nombre, String detalle, int valor) {
        super(codigo, nombre);
        this.detalle = detalle;
        this.valor = valor;
    }

    // Adaptar al enunciado: cálculo del primer tipo
    @Override
    public int calcular() {
        return getCantidadDisponible() + this.valor;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Detalle: " + this.detalle + "\n"
                + "Valor: " + this.valor + "\n"
                + "Resultado: " + calcular() + "\n";
    }
}