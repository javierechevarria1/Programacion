import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static int contadorSocios = 0;

    private final String nombre;
    private final String dni;
    private final String numSocio;
    private final String direccion;
    private final LocalDate fechaNacimiento;
    private LocalDate fechaBaja;

    // Un array para las películas pendientes y otro para el historial
    private Pelicula[] peliculasAlquiladas;
    private Pelicula[] historial;
    private int numPeliculas;
    private int numAlquileres;

    public Cliente(String nombre, String dni, String direccion, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.dni = dni.toUpperCase();
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaBaja = null;

        contadorSocios++;
        this.numSocio = String.format("S-%04d", contadorSocios);

        this.peliculasAlquiladas = new Pelicula[10];
        this.historial = new Pelicula[10];
        this.numPeliculas = 0;
        this.numAlquileres = 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDni() {
        return this.dni;
    }

    public String getNumSocio() {
        return this.numSocio;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String mostrarInfoCliente() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder();
        texto.append("Nombre: ").append(this.nombre).append("\n");
        texto.append("DNI: ").append(this.dni).append("\n");
        texto.append("Número de socio: ").append(this.numSocio).append("\n");
        texto.append("Dirección: ").append(this.direccion).append("\n");
        texto.append("Fecha de nacimiento: ")
                .append(this.fechaNacimiento.format(FORMATO_FECHA)).append("\n");

        texto.append("Fecha de baja: ");
        if (this.fechaBaja == null) {
            texto.append("Sin fecha\n");
        } else {
            texto.append(this.fechaBaja.format(FORMATO_FECHA)).append("\n");
        }

        return texto.toString();
    }

    // Mostrar el historial empezando por el último alquiler
    public String mostrarPeliculasAlquiladas() {
        if (this.numAlquileres == 0) {
            return "No hay películas en el historial.\n";
        }

        StringBuilder texto = new StringBuilder();
        for (int i = this.numAlquileres - 1; i >= 0; i--) {
            texto.append(this.historial[i].getTitulo()).append("\n");
        }
        return texto.toString();
    }

    public void alquilarPelicula(Pelicula pelicula) {
        if (this.numPeliculas == this.peliculasAlquiladas.length) {
            this.peliculasAlquiladas = aumentarPeliculas(this.peliculasAlquiladas);
        }
        if (this.numAlquileres == this.historial.length) {
            this.historial = aumentarPeliculas(this.historial);
        }

        this.peliculasAlquiladas[this.numPeliculas] = pelicula;
        this.numPeliculas++;

        this.historial[this.numAlquileres] = pelicula;
        this.numAlquileres++;
    }

    public boolean devolverPelicula(Pelicula pelicula) {
        for (int i = 0; i < this.numPeliculas; i++) {
            if (this.peliculasAlquiladas[i] == pelicula) {
                // Mover las películas siguientes para tapar el hueco
                for (int j = i; j < this.numPeliculas - 1; j++) {
                    this.peliculasAlquiladas[j] = this.peliculasAlquiladas[j + 1];
                }
                this.numPeliculas--;
                this.peliculasAlquiladas[this.numPeliculas] = null;
                return true;
            }
        }
        return false;
    }

    public boolean tienePeliculasAlquiladas() {
        return this.numPeliculas > 0;
    }

    private Pelicula[] aumentarPeliculas(Pelicula[] peliculas) {
        Pelicula[] auxiliar = new Pelicula[peliculas.length * 2];
        for (int i = 0; i < peliculas.length; i++) {
            auxiliar[i] = peliculas[i];
        }
        return auxiliar;
    }

    // Comprobar los ocho dígitos y calcular la letra del DNI
    public static boolean validarDni(String dni) {
        if (dni == null || dni.length() != 9) {
            return false;
        }

        dni = dni.toUpperCase();
        int numero = 0;

        for (int i = 0; i < 8; i++) {
            char digito = dni.charAt(i);
            if (digito < '0' || digito > '9') {
                return false;
            }
            numero = numero * 10 + (digito - '0');
        }

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return dni.charAt(8) == letras.charAt(numero % 23);
    }

    public static boolean esMayorDeEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            return false;
        }

        LocalDate hoy = LocalDate.now();
        int diferencia = hoy.getYear() - fechaNacimiento.getYear();

        if (diferencia > 18) {
            return true;
        }

        if (diferencia < 18) {
            return false;
        }

        // Con 18 años de diferencia, comprobar si ya cumplió años
        if (hoy.getMonthValue() != fechaNacimiento.getMonthValue()) {
            return hoy.getMonthValue() > fechaNacimiento.getMonthValue();
        }

        return hoy.getDayOfMonth() >= fechaNacimiento.getDayOfMonth();
    }
}