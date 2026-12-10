package DawVengadores;

public class HeroeSobrenatural extends Superheroe {

    private String habilidad;
    private int nivelPoder;

    public HeroeSobrenatural(String codigo, String nombre, String habilidad,
                             int nivelPoder) {
        // Llamar al constructor de la clase padre
        super(codigo, nombre);
        this.habilidad = habilidad;
        this.nivelPoder = nivelPoder;
    }

    public String getHabilidad() {
        return this.habilidad;
    }

    public int getNivelPoder() {
        return this.nivelPoder;
    }

    // El nivel de poder cuenta el doble
    @Override
    public int calcularPoder() {
        return this.energia + this.nivelPoder * 2;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Habilidad: " + this.habilidad + "\n"
                + "Nivel de poder: " + this.nivelPoder + "\n"
                + "Poder: " + calcularPoder() + "\n";
    }
}