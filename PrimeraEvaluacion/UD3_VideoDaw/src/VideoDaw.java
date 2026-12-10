import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class VideoDaw {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final int SEGUNDOS_MAXIMOS = 172800;

    private final String cif;
    private final String direccion;
    private final LocalDate fechaAlta;
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;
    private int contadorPeliculas;
    private int contadorClientes;

    public VideoDaw(String cif, String direccion, LocalDate fechaAlta) {
        this.cif = cif;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;
        this.peliculasRegistradas = new Pelicula[100];
        this.clientesRegistrados = new Cliente[100];
        this.contadorPeliculas = 0;
        this.contadorClientes = 0;
    }

    public String getCif() {
        return this.cif;
    }

    public String mostrarInfoVideoClub() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder();
        texto.append("CIF: ").append(this.cif).append("\n");
        texto.append("Dirección: ").append(this.direccion).append("\n");
        texto.append("Fecha de alta: ").append(this.fechaAlta.format(FORMATO_FECHA)).append("\n");
        return texto.toString();
    }

    // Buscar solo en las posiciones ocupadas
    public Pelicula buscarPelicula(String codigo) {
        for (int i = 0; i < this.contadorPeliculas; i++) {
            if (this.peliculasRegistradas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.peliculasRegistradas[i];
            }
        }
        return null;
    }

    public Cliente buscarCliente(String dni) {
        for (int i = 0; i < this.contadorClientes; i++) {
            if (this.clientesRegistrados[i].getDni().equalsIgnoreCase(dni)) {
                return this.clientesRegistrados[i];
            }
        }
        return null;
    }

    public boolean registrarPelicula(Pelicula pelicula) {
        if (pelicula == null || !tieneTexto(pelicula.getTitulo())
                || pelicula.getGenero() == null || pelicula.getFechaBaja() != null
                || buscarPelicula(pelicula.getCodigo()) != null) {
            return false;
        }

        if (this.contadorPeliculas == this.peliculasRegistradas.length) {
            aumentarPeliculas();
        }

        this.peliculasRegistradas[this.contadorPeliculas] = pelicula;
        this.contadorPeliculas++;
        return true;
    }

    // Comprobar los datos y evitar que se repita el DNI
    public boolean registrarCliente(Cliente cliente) {
        if (cliente == null || !Cliente.validarDni(cliente.getDni())
                || !Cliente.esMayorDeEdad(cliente.getFechaNacimiento())
                || !tieneTexto(cliente.getNombre()) || !tieneTexto(cliente.getDireccion())
                || cliente.getFechaBaja() != null || buscarCliente(cliente.getDni()) != null) {
            return false;
        }

        if (this.contadorClientes == this.clientesRegistrados.length) {
            aumentarClientes();
        }

        this.clientesRegistrados[this.contadorClientes] = cliente;
        this.contadorClientes++;
        return true;
    }

    public String mostrarPeliculasRegistradas() {
        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < this.contadorPeliculas; i++) {
            if (this.peliculasRegistradas[i].getFechaBaja() == null) {
                texto.append(this.peliculasRegistradas[i].mostrarInfoPelicula()).append("\n");
            }
        }

        if (texto.length() == 0) {
            return "No hay películas de alta.";
        }
        return texto.toString();
    }

    public String mostrarClientesRegistrados() {
        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < this.contadorClientes; i++) {
            if (this.clientesRegistrados[i].getFechaBaja() == null) {
                texto.append(this.clientesRegistrados[i].mostrarInfoCliente()).append("\n");
            }
        }

        if (texto.length() == 0) {
            return "No hay clientes de alta.";
        }
        return texto.toString();
    }

    public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente) {
        if (pelicula == null || cliente == null || pelicula.isAlquilada()
                || pelicula.getFechaBaja() != null || cliente.getFechaBaja() != null
                || buscarPelicula(pelicula.getCodigo()) != pelicula
                || buscarCliente(cliente.getDni()) != cliente) {
            return false;
        }

        cliente.alquilarPelicula(pelicula);
        pelicula.setFechaAlquiler(LocalDateTime.now());
        pelicula.setAlquilada(true);
        return true;
    }

    public boolean devolverPelicula(Pelicula pelicula, Cliente cliente) {
        if (pelicula == null || cliente == null || !pelicula.isAlquilada()
                || pelicula.getFechaAlquiler() == null
                || buscarPelicula(pelicula.getCodigo()) != pelicula
                || buscarCliente(cliente.getDni()) != cliente) {
            return false;
        }

        // Solo puede devolverla el cliente que la alquiló
        if (!cliente.devolverPelicula(pelicula)) {
            return false;
        }

        long segundosAlquiler = pelicula.getFechaAlquiler().toEpochSecond(ZoneOffset.UTC);
        long segundosActuales = LocalDateTime.now().toEpochSecond(ZoneOffset.UTC);

        // Avisar si han pasado más de 48 horas
        if (segundosActuales - segundosAlquiler > SEGUNDOS_MAXIMOS) {
            System.out.println("Advertencia: has superado las 48 horas.");
        }

        pelicula.setAlquilada(false);
        pelicula.setFechaAlquiler(null);
        return true;
    }

    public boolean darBajaCliente(Cliente cliente) {
        if (cliente == null || cliente.getFechaBaja() != null
                || buscarCliente(cliente.getDni()) != cliente) {
            return false;
        }

        if (cliente.tienePeliculasAlquiladas()) {
            System.out.println("El cliente todavía tiene películas alquiladas.");
            return false;
        }

        cliente.setFechaBaja(LocalDate.now());
        return true;
    }

    public boolean darBajaPelicula(Pelicula pelicula) {
        if (pelicula == null || pelicula.getFechaBaja() != null || pelicula.isAlquilada()
                || buscarPelicula(pelicula.getCodigo()) != pelicula) {
            return false;
        }

        pelicula.setFechaBaja(LocalDate.now());
        return true;
    }

    // Copiar los datos a un array del doble de tamaño
    private void aumentarPeliculas() {
        Pelicula[] auxiliar = new Pelicula[this.peliculasRegistradas.length * 2];
        for (int i = 0; i < this.contadorPeliculas; i++) {
            auxiliar[i] = this.peliculasRegistradas[i];
        }
        this.peliculasRegistradas = auxiliar;
    }

    private void aumentarClientes() {
        Cliente[] auxiliar = new Cliente[this.clientesRegistrados.length * 2];
        for (int i = 0; i < this.contadorClientes; i++) {
            auxiliar[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = auxiliar;
    }

    // Comprobar el formato del CIF
    public static boolean validarCif(String cif) {
        if (cif == null || cif.length() != 9) {
            return false;
        }

        cif = cif.toUpperCase();
        if ("ABCDEFGHJNPQRSUVW".indexOf(cif.charAt(0)) == -1) {
            return false;
        }

        for (int i = 1; i < 8; i++) {
            char digito = cif.charAt(i);
            if (digito < '0' || digito > '9') {
                return false;
            }
        }

        char ultimo = cif.charAt(8);
        return (ultimo >= '0' && ultimo <= '9')
                || (ultimo >= 'A' && ultimo <= 'J');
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
}