package DawZelda_HerenciaNiveles;

import java.time.LocalDate;

public class Grupo {

    public static final int MAX_PERSONAJES = 100;

    private String nombre;
    private LocalDate fechaAlta;
    private Personaje[] personajes;
    private int contadorPersonajes;

    public Grupo(String nombre) {
        this.nombre = nombre;
        this.fechaAlta = LocalDate.now();
        this.personajes = new Personaje[MAX_PERSONAJES];
        this.contadorPersonajes = 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public int getContadorPersonajes() {
        return this.contadorPersonajes;
    }

    // Buscar solo en las posiciones ocupadas del array
    public Personaje buscarPersonaje(String codigo) {
        for (int i = 0; i < this.contadorPersonajes; i++) {
            if (this.personajes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.personajes[i];
            }
        }
        return null;
    }

    // Guardar al personaje si hay sitio y el código está libre
    public boolean registrarPersonaje(Personaje personaje) {
        if (personaje == null || this.contadorPersonajes >= MAX_PERSONAJES
                || buscarPersonaje(personaje.getCodigo()) != null) {
            return false;
        }

        this.personajes[this.contadorPersonajes] = personaje;
        this.contadorPersonajes++;
        return true;
    }

    public boolean eliminarPersonaje(String codigo) {
        for (int i = 0; i < this.contadorPersonajes; i++) {
            if (this.personajes[i].getCodigo().equalsIgnoreCase(codigo)) {
                // Mover los personajes siguientes para tapar el hueco
                for (int j = i; j < this.contadorPersonajes - 1; j++) {
                    this.personajes[j] = this.personajes[j + 1];
                }

                this.contadorPersonajes--;
                this.personajes[this.contadorPersonajes] = null;
                return true;
            }
        }
        return false;
    }

    public String mostrarPersonajes() {
        if (this.contadorPersonajes == 0) {
            return "No hay personajes registrados.";
        }

        // Juntar los datos de todos los personajes del grupo
        String datos = "";
        for (int i = 0; i < this.contadorPersonajes; i++) {
            datos += this.personajes[i].mostrarDatos() + "\n";
        }
        return datos;
    }
}