package DawVengadores;

import java.time.LocalDate;

public class Equipo {

    public static final int MAX_HEROES = 100;

    private String nombre;
    private LocalDate fechaAlta;
    private Superheroe[] heroes;
    private int contadorHeroes;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.fechaAlta = LocalDate.now();
        this.heroes = new Superheroe[MAX_HEROES];
        this.contadorHeroes = 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public int getContadorHeroes() {
        return this.contadorHeroes;
    }

    // Buscar por código en las posiciones ocupadas del array
    public Superheroe buscarHeroe(String codigo) {
        for (int i = 0; i < this.contadorHeroes; i++) {
            if (this.heroes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.heroes[i];
            }
        }
        return null;
    }

    // Guardar al héroe si hay espacio y su código no está repetido
    public boolean registrarHeroe(Superheroe heroe) {
        if (heroe == null || this.contadorHeroes >= MAX_HEROES
                || buscarHeroe(heroe.getCodigo()) != null) {
            return false;
        }

        this.heroes[this.contadorHeroes] = heroe;
        this.contadorHeroes++;
        return true;
    }

    public boolean eliminarHeroe(String codigo) {
        for (int i = 0; i < this.contadorHeroes; i++) {
            if (this.heroes[i].getCodigo().equalsIgnoreCase(codigo)) {
                // Mover los héroes siguientes para tapar el hueco
                for (int j = i; j < this.contadorHeroes - 1; j++) {
                    this.heroes[j] = this.heroes[j + 1];
                }

                this.contadorHeroes--;
                this.heroes[this.contadorHeroes] = null;
                return true;
            }
        }
        return false;
    }

    public String mostrarHeroes() {
        if (this.contadorHeroes == 0) {
            return "No hay héroes registrados.";
        }

        // Juntar los datos de todos los héroes registrados
        String datos = "";
        for (int i = 0; i < this.contadorHeroes; i++) {
            datos += this.heroes[i].mostrarDatos() + "\n";
        }
        return datos;
    }
}