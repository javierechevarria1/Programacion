package Plantilla;

public class ClaseHija2 extends ClasePadre {

    // Adaptar al enunciado: atributo propio de la segunda clase
    private int valor;

    public ClaseHija2(String codigo, String nombre, int valor) {
        super(codigo, nombre);
        this.valor = valor;
    }

    // Adaptar al enunciado: fórmula de la segunda clase
    @Override
    public int calcular() {
        return getCantidadDisponible() + this.valor * 2;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Tipo: 2\n"
                + "Valor: " + this.valor + "\n"
                + "Resultado: " + calcular() + "\n";
    }
}