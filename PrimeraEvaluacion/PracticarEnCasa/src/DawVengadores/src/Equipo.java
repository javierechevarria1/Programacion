import java.time.LocalDate;

public class Equipo {
    // Atributos del equipo
    private String nombre;
    private LocalDate fechaAlta;
    // Atributos de la coleccion de heroes
    private Superheroe[] heroes;
    private int contadorHeroes;
    // Constante del maximo de heroes
    public static final int MAX_HEROES = 100;

    // Constructor
    public Equipo(String nombre) {
        this.nombre = nombre;
        this.fechaAlta = LocalDate.now();
        this.heroes = new Superheroe[MAX_HEROES];
        this.contadorHeroes = 0;
    }
    // Getters
    public String getNombre() { return this.nombre; }
    public LocalDate getFechaAlta() { return this.fechaAlta; }
    public int getContadorHeroes() { return this.contadorHeroes; }

    // Buscar un heroe por su codigo
    public Superheroe buscarHeroe(String codigo) {
        for (int i = 0; i < this.contadorHeroes; i++) {
            if (this.heroes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.heroes[i];
            }
        }
        return null;
    }

    // Registrar un heroe comprobando que no este repetido y que haya sitio
    public boolean registrarHeroe(Superheroe h) {
        if (h == null || this.contadorHeroes >= MAX_HEROES || this.buscarHeroe(h.getCodigo()) != null) {
            return false;
        }
        // Guardar el heroe en el array
        this.heroes[this.contadorHeroes] = h;
        this.contadorHeroes++;
        return true;
    }

    // Eliminar un heroe por su codigo
    public boolean eliminarHeroe(String codigo) {
        for (int i = 0; i < this.contadorHeroes; i++) {
            if (this.heroes[i].getCodigo().equalsIgnoreCase(codigo)) {
                // Mover los heroes una posicion para no dejar huecos
                for (int j = i; j < this.contadorHeroes - 1; j++) {
                    this.heroes[j] = this.heroes[j + 1];
                }
                // Reducir el contador y dejar la ultima posicion a null
                this.contadorHeroes--;
                this.heroes[this.contadorHeroes] = null;
                return true;
            }
        }
        return false;
    }

    // Devolver los datos de todos los heroes en un String
    public String mostrarHeroes() {
        StringBuilder sb = new StringBuilder();
        if (this.contadorHeroes == 0) {
            sb.append("No hay heroes registrados.");
        } else {
            for (int i = 0; i < this.contadorHeroes; i++) {
                sb.append(this.heroes[i].toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
