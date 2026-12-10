package Plantilla_HerenciaNiveles;

public class Gestion {

    private Coleccion coleccion;

    public Gestion(Coleccion coleccion) {
        this.coleccion = coleccion;
    }

    // Adaptar al enunciado: aquí se valida el código y el nombre
    public boolean registrar(ClasePadre objeto) {
        if (objeto == null || !tieneTexto(objeto.getCodigo())
                || !tieneTexto(objeto.getNombre())) {
            return false;
        }

        return this.coleccion.registrar(objeto);
    }

    // Comprobar que hay algo más que espacios o tabulaciones
    public static boolean tieneTexto(String texto) {
        if (texto == null) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != ' ' && texto.charAt(i) != '\t') {
                return true;
            }
        }
        return false;
    }

    public ClasePadre buscar(String codigo) {
        return this.coleccion.buscar(codigo);
    }

    public boolean eliminar(String codigo) {
        return this.coleccion.eliminar(codigo);
    }

    public String mostrar() {
        return this.coleccion.mostrar();
    }

    // Buscar el objeto antes de realizar la operación
    public boolean realizarOperacion(String codigo, int cantidad) {
        ClasePadre objeto = buscar(codigo);
        if (objeto != null) {
            return objeto.realizarOperacion(cantidad);
        }
        return false;
    }
}