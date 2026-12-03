public class ClaseNieta extends ClaseHija1 {
    // Atributos propios

    // Constructor
    public ClaseNieta(String codigo, String nombre) {
        super(codigo, nombre);
        // Inicializar los atributos propios
    }

    // Getters y setters

    // Sobrescribir el metodo heredado
    @Override
    public int calcular() {
        // Completar segun el enunciado
        return 0;
    }

    @Override
    public String toString() {
        // Utilizar super.toString() y añadir los datos propios
        return "";
    }
}
