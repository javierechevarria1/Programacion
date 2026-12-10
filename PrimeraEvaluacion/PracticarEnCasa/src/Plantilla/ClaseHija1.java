package Plantilla;

public class ClaseHija1 extends ClasePadre {

    // Adaptar al enunciado: atributo propio de la primera clase
    private int valor;

    public ClaseHija1(String codigo, String nombre, int valor) {
        super(codigo, nombre);
        this.valor = valor;
    }

    // Adaptar al enunciado: fórmula de la primera clase
    @Override
    public int calcular() {
        return getCantidadDisponible() + this.valor;
    }

    // Añadir los datos propios a los datos comunes
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Tipo: 1\n"
                + "Valor: " + this.valor + "\n"
                + "Resultado: " + calcular() + "\n";
    }
}