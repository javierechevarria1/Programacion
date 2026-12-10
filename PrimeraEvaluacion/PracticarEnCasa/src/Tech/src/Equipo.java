import java.time.LocalDate;

public class Equipo {

    private static final int MAX_NINJAS = 10;

    private final String nombreEquipo;
    private final String codigoEquipo;
    private final LocalDate fechaCreacion;
    private final String sensei;
    private final Ninja[] ninjasRegistrados;
    private int contadorNinjas;

    public Equipo(String nombreEquipo, String codigoEquipo, String sensei) {
        this.nombreEquipo = nombreEquipo;
        this.codigoEquipo = codigoEquipo;
        this.sensei = sensei;
        this.fechaCreacion = LocalDate.now();
        this.ninjasRegistrados = new Ninja[MAX_NINJAS];
        this.contadorNinjas = 0;
    }

    public String getCodigoEquipo() {
        return this.codigoEquipo;
    }

    public int getContadorNinjas() {
        return this.contadorNinjas;
    }

    public Ninja getNinja(int posicion) {
        return this.ninjasRegistrados[posicion];
    }

    public Ninja buscarNinja(String dni) {
        for (int i = 0; i < this.contadorNinjas; i++) {
            if (this.ninjasRegistrados[i].getDni().equalsIgnoreCase(dni)) {
                return this.ninjasRegistrados[i];
            }
        }
        return null;
    }

    public boolean registrarNinja(Ninja ninja) {
        if (ninja == null || this.contadorNinjas == this.ninjasRegistrados.length
                || buscarNinja(ninja.getDni()) != null) {
            return false;
        }

        this.ninjasRegistrados[this.contadorNinjas] = ninja;
        this.contadorNinjas++;
        return true;
    }

    public boolean eliminarNinja(String dni) {
        for (int i = 0; i < this.contadorNinjas; i++) {
            if (this.ninjasRegistrados[i].getDni().equalsIgnoreCase(dni)) {
                // Desplazar los ninjas siguientes para tapar el hueco
                for (int j = i; j < this.contadorNinjas - 1; j++) {
                    this.ninjasRegistrados[j] = this.ninjasRegistrados[j + 1];
                }

                this.contadorNinjas--;
                this.ninjasRegistrados[this.contadorNinjas] = null;
                return true;
            }
        }
        return false;
    }

    public String informacionEquipo() {
        String info = "Equipo: " + this.nombreEquipo + "\n";
        info += "Código: " + this.codigoEquipo + "\n";
        info += "Fecha de creación: " + this.fechaCreacion + "\n";
        info += "Sensei: " + this.sensei + "\n";
        info += "Ninjas registrados: " + this.contadorNinjas + "\n";

        for (int i = 0; i < this.contadorNinjas; i++) {
            info += "\n" + this.ninjasRegistrados[i].informacionNinja();
        }

        return info;
    }
}