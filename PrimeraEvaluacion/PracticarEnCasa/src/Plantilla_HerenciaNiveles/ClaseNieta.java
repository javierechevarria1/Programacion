package Plantilla_HerenciaNiveles;

public class ClaseNieta extends ClaseHija1 {

    // Adaptar al enunciado: dato propio de la clase nieta
    private String extra;

    public ClaseNieta(String codigo, String nombre, String detalle,
                      int valor, String extra) {
        // ClaseHija1 inicializa los datos heredados
        super(codigo, nombre, detalle, valor);
        this.extra = extra;
    }

    // Adaptar al enunciado: reutilizar el cálculo heredado y sumarle 10
    @Override
    public int calcular() {
        return super.calcular() + 10;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + "Extra: " + this.extra + "\n";
    }
}