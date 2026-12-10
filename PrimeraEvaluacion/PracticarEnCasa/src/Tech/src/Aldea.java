import java.time.LocalDate;

public class Aldea {

    private static final int MAX_EQUIPOS = 10;

    private final String nombreAldea;
    private final String codigoAldea;
    private final LocalDate fechaCreacion;
    private final String kage;
    private final Equipo[] equiposRegistrados;
    private int contadorEquipos;

    public Aldea(String nombreAldea, String kage, String codigoAldea) {
        this.nombreAldea = nombreAldea;
        this.kage = kage;
        this.codigoAldea = codigoAldea;
        this.fechaCreacion = LocalDate.now();
        this.equiposRegistrados = new Equipo[MAX_EQUIPOS];
        this.contadorEquipos = 0;
    }

    public String informacionAldea() {
        return "Nombre de la aldea: " + this.nombreAldea + "\n"
                + "Código: " + this.codigoAldea + "\n"
                + "Fecha de creación: " + this.fechaCreacion + "\n"
                + "Kage: " + this.kage + "\n"
                + "Equipos registrados: " + this.contadorEquipos + "\n"
                + "Ninjas registrados: " + numeroNinjas() + "\n";
    }

    // Registrar el equipo si hay sitio y el código está libre
    public boolean registrarEquipo(Equipo equipo) {
        if (equipo == null || this.contadorEquipos == this.equiposRegistrados.length
                || buscarEquipo(equipo.getCodigoEquipo()) != null) {
            return false;
        }

        this.equiposRegistrados[this.contadorEquipos] = equipo;
        this.contadorEquipos++;
        return true;
    }

    public Equipo buscarEquipo(String codigo) {
        for (int i = 0; i < this.contadorEquipos; i++) {
            if (this.equiposRegistrados[i].getCodigoEquipo().equalsIgnoreCase(codigo)) {
                return this.equiposRegistrados[i];
            }
        }
        return null;
    }

    public String mostrarEquipos() {
        if (this.contadorEquipos == 0) {
            return "No hay equipos registrados.";
        }

        String info = "";
        for (int i = 0; i < this.contadorEquipos; i++) {
            info += this.equiposRegistrados[i].informacionEquipo() + "\n";
        }
        return info;
    }

    public int numeroNinjas() {
        int total = 0;
        for (int i = 0; i < this.contadorEquipos; i++) {
            total += this.equiposRegistrados[i].getContadorNinjas();
        }
        return total;
    }

    public boolean registrarNinja(Ninja ninja, String codigoEquipo) {
        Equipo equipo = buscarEquipo(codigoEquipo);

        if (ninja == null || equipo == null || buscarEquipoPorDni(ninja.getDni()) != null) {
            return false;
        }

        return equipo.registrarNinja(ninja);
    }

    private Equipo buscarEquipoPorDni(String dni) {
        for (int i = 0; i < this.contadorEquipos; i++) {
            if (this.equiposRegistrados[i].buscarNinja(dni) != null) {
                return this.equiposRegistrados[i];
            }
        }
        return null;
    }

    public boolean cambiarNinja(String dni, String codigoDestino) {
        Equipo origen = buscarEquipoPorDni(dni);
        Equipo destino = buscarEquipo(codigoDestino);

        if (origen == null || destino == null || origen == destino) {
            return false;
        }

        // Guardarlo primero en el destino. Si está lleno, se queda en el origen.
        Ninja ninja = origen.buscarNinja(dni);
        if (!destino.registrarNinja(ninja)) {
            return false;
        }

        origen.eliminarNinja(dni);
        return true;
    }

    public boolean eliminarNinja(String dni) {
        Equipo equipo = buscarEquipoPorDni(dni);
        return equipo != null && equipo.eliminarNinja(dni);
    }

    public String estadisticas() {
        int total = numeroNinjas();
        if (total == 0) {
            return "No hay ninjas registrados.";
        }

        double sumaAtaque = 0;
        double sumaDefensa = 0;

        // Recorrer los equipos y los ninjas de cada equipo
        for (int i = 0; i < this.contadorEquipos; i++) {
            Equipo equipo = this.equiposRegistrados[i];

            for (int j = 0; j < equipo.getContadorNinjas(); j++) {
                Ninja ninja = equipo.getNinja(j);
                sumaAtaque += ninja.getAtaque();
                sumaDefensa += ninja.getDefensa();
            }
        }

        return "Total de ninjas: " + total + "\n"
                + "Ataque medio: " + sumaAtaque / total + "\n"
                + "Defensa media: " + sumaDefensa / total;
    }
}