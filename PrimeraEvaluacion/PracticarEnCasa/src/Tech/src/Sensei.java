import java.time.LocalDate;

public class Sensei extends Ninja {

    private final String codigoSensei;
    private final double estrategia;
    private final double liderazgo;

    public Sensei(String nombre, String direccion, String dni, LocalDate fechaNacimiento,
                  Chakra chakra, Rango rango, String tecnicaSecreta, double ataque,
                  double defensa, String codigoSensei, double estrategia, double liderazgo) {
        super(nombre, direccion, dni, fechaNacimiento, chakra, rango,
                tecnicaSecreta, ataque, defensa);

        this.codigoSensei = codigoSensei;
        this.estrategia = estrategia;
        this.liderazgo = liderazgo;
    }

    // Añadir los datos propios a los del ninja
    @Override
    public String informacionNinja() {
        return super.informacionNinja()
                + "Código de sensei: " + this.codigoSensei + "\n"
                + "Estrategia: " + this.estrategia + "\n"
                + "Liderazgo: " + this.liderazgo + "\n";
    }
}