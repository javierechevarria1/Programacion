import java.time.LocalDate;

public class Grupo {
    // Atributos del grupo
    private String nombre;
    private LocalDate fechaAlta;
    // Atributos de la coleccion de personajes
    private Personaje[] personajes;
    private int contadorPersonajes;
    // Constante del maximo de personajes
    public static final int MAX_PERSONAJES = 100;

    // Constructor
    public Grupo(String nombre) {
        this.nombre = nombre;
        this.fechaAlta = LocalDate.now();
        this.personajes = new Personaje[MAX_PERSONAJES];
        this.contadorPersonajes = 0;
    }
    // Getters
    public String getNombre() { return this.nombre; }
    public LocalDate getFechaAlta() { return this.fechaAlta; }
    public int getContadorPersonajes() { return this.contadorPersonajes; }

    // Buscar un personaje por su codigo
    public Personaje buscarPersonaje(String codigo) {
        for (int i = 0; i < this.contadorPersonajes; i++) {
            if (this.personajes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.personajes[i];
            }
        }
        return null;
    }

    // Registrar un personaje comprobando que no este repetido y que haya sitio
    public boolean registrarPersonaje(Personaje h) {
        if (h == null || this.contadorPersonajes >= MAX_PERSONAJES || this.buscarPersonaje(h.getCodigo()) != null) {
            return false;
        }
        // Guardar el personaje en el array
        this.personajes[this.contadorPersonajes] = h;
        this.contadorPersonajes++;
        return true;
    }

    // Eliminar un personaje por su codigo
    public boolean eliminarPersonaje(String codigo) {
        for (int i = 0; i < this.contadorPersonajes; i++) {
            if (this.personajes[i].getCodigo().equalsIgnoreCase(codigo)) {
                // Mover los personajes una posicion para no dejar huecos
                for (int j = i; j < this.contadorPersonajes - 1; j++) {
                    this.personajes[j] = this.personajes[j + 1];
                }
                // Reducir el contador y dejar la ultima posicion a null
                this.contadorPersonajes--;
                this.personajes[this.contadorPersonajes] = null;
                return true;
            }
        }
        return false;
    }

    // Devolver los datos de todos los personajes en un String
    public String mostrarPersonajes() {
        StringBuilder sb = new StringBuilder();
        if (this.contadorPersonajes == 0) {
            sb.append("No hay personajes registrados.");
        } else {
            for (int i = 0; i < this.contadorPersonajes; i++) {
                sb.append(this.personajes[i].toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
