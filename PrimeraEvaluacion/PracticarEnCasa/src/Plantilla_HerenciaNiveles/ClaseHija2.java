package Plantilla_HerenciaNiveles;

public class ClaseHija2 extends ClasePadre {

    // Adaptar al enunciado: datos propios del segundo tipo
    private String detalle;
    private int valor;

    public ClaseHija2(String codigo, String nombre, String detalle, int valor) {
        super(codigo, nombre);
        this.detalle = detalle;
        this.valor = valor;
    }

    // Adaptar al enunciado: cálculo del segundo tipo
    @Override
    public int calcular() {
        return getCantidadDisponible() + this.valor * 2;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Detalle: " + this.detalle + "\n"
                + "Valor: " + this.valor + "\n"
                + "Resultado: " + calcular() + "\n";
    }
}