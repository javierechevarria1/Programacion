import java.time.LocalDate;

public class Ninja extends Persona {

    private static int contadorNinjas = 0;

    private final String idNinja;
    private final Chakra chakra;
    private final Rango rango;
    private final String tecnicaSecreta;
    private final LocalDate fechaAlta;
    private final double ataque;
    private final double defensa;

    public Ninja(String nombre, String direccion, String dni, LocalDate fechaNacimiento,
                 Chakra chakra, Rango rango, String tecnicaSecreta,
                 double ataque, double defensa) {
        super(nombre, direccion, dni, fechaNacimiento);

        // Generar el identificador con un contador, como en VideoDaw
        contadorNinjas++;
        this.idNinja = String.format("N-%03d", contadorNinjas);
        this.chakra = chakra;
        this.rango = rango;
        this.tecnicaSecreta = tecnicaSecreta;
        this.fechaAlta = LocalDate.now();
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public double getAtaque() {
        return this.ataque;
    }

    public double getDefensa() {
        return this.defensa;
    }

    public String informacionNinja() {
        return super.informacionPersona()
                + "ID ninja: " + this.idNinja + "\n"
                + "Chakra: " + this.chakra + "\n"
                + "Rango: " + this.rango + "\n"
                + "Técnica secreta: " + this.tecnicaSecreta + "\n"
                + "Fecha de alta: " + this.fechaAlta + "\n"
                + "Ataque: " + this.ataque + "\n"
                + "Defensa: " + this.defensa + "\n";
    }
}