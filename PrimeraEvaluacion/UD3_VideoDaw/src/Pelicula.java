import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pelicula {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FORMATO_ALQUILER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contador = 0;

    private final String titulo;
    private final String codigo;
    private final Genero genero;
    private final LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaAlquiler;
    private boolean alquilada;

    public Pelicula(String titulo, Genero genero, LocalDate fechaRegistro) {
        this.titulo = titulo;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.fechaBaja = null;
        this.fechaAlquiler = null;
        this.alquilada = false;

        // Generar un código distinto para cada película
        contador++;
        this.codigo = String.format("P-%04d", contador);
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Genero getGenero() {
        return this.genero;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    public LocalDateTime getFechaAlquiler() {
        return this.fechaAlquiler;
    }

    public boolean isAlquilada() {
        return this.alquilada;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setAlquilada(boolean alquilada) {
        this.alquilada = alquilada;
    }

    public String mostrarInfoPelicula() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder();
        texto.append("Título: ").append(this.titulo).append("\n");
        texto.append("Código: ").append(this.codigo).append("\n");
        texto.append("Género: ").append(this.genero).append("\n");
        texto.append("Fecha de registro: ")
                .append(this.fechaRegistro.format(FORMATO_FECHA)).append("\n");
        texto.append("Alquilada: ").append(this.alquilada).append("\n");

        texto.append("Fecha de alquiler: ");
        if (this.fechaAlquiler == null) {
            texto.append("Sin fecha\n");
        } else {
            texto.append(this.fechaAlquiler.format(FORMATO_ALQUILER)).append("\n");
        }

        texto.append("Fecha de baja: ");
        if (this.fechaBaja == null) {
            texto.append("Sin fecha\n");
        } else {
            texto.append(this.fechaBaja.format(FORMATO_FECHA)).append("\n");
        }

        return texto.toString();
    }
}