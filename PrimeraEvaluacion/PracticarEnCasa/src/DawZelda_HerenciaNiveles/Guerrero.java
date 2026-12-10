package DawZelda_HerenciaNiveles;

public class Guerrero extends Personaje {

    private String arma;
    private int nivelFuerza;

    public Guerrero(String codigo, String nombre, String arma, int nivelFuerza) {
        // Inicializar los datos comunes con el constructor de Personaje
        super(codigo, nombre);
        this.arma = arma;
        this.nivelFuerza = nivelFuerza;
    }

    public String getArma() {
        return this.arma;
    }

    public int getNivelFuerza() {
        return this.nivelFuerza;
    }

    @Override
    public int calcularPoder() {
        return this.energia + this.nivelFuerza;
    }

    // Añadir el arma y la fuerza a los datos comunes
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Arma: " + this.arma + "\n"
                + "Nivel de fuerza: " + this.nivelFuerza + "\n"
                + "Poder: " + calcularPoder() + "\n";
    }
}