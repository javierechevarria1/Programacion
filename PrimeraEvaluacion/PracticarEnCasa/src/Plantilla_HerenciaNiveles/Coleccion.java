package Plantilla_HerenciaNiveles;

public class Coleccion {

    // Adaptar al enunciado: tamaño máximo del array
    public static final int MAX_OBJETOS = 100;

    private ClasePadre[] objetos;
    private int contador;

    public Coleccion() {
        this.objetos = new ClasePadre[MAX_OBJETOS];
        this.contador = 0;
    }

    // Guardar el objeto si hay sitio y el código está libre
    public boolean registrar(ClasePadre objeto) {
        if (objeto == null || objeto.getCodigo() == null
                || this.contador == MAX_OBJETOS
                || buscar(objeto.getCodigo()) != null) {
            return false;
        }

        this.objetos[this.contador] = objeto;
        this.contador++;
        return true;
    }

    // Buscar solo en las posiciones ocupadas
    public ClasePadre buscar(String codigo) {
        for (int i = 0; i < this.contador; i++) {
            if (this.objetos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.objetos[i];
            }
        }
        return null;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < this.contador; i++) {
            if (this.objetos[i].getCodigo().equalsIgnoreCase(codigo)) {
                // Mover los objetos siguientes para tapar el hueco
                for (int j = i; j < this.contador - 1; j++) {
                    this.objetos[j] = this.objetos[j + 1];
                }

                this.contador--;
                this.objetos[this.contador] = null;
                return true;
            }
        }
        return false;
    }

    public String mostrar() {
        if (this.contador == 0) {
            return "No hay objetos registrados.";
        }

        String datos = "";
        for (int i = 0; i < this.contador; i++) {
            datos += this.objetos[i].mostrarDatos() + "\n";
        }
        return datos;
    }
}