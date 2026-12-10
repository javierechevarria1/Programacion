package DawVengadores;

public class HeroeTecnologico extends Superheroe {

    private String armadura;
    private int nivelTecnologia;

    public HeroeTecnologico(String codigo, String nombre, String armadura,
                            int nivelTecnologia) {
        // Llamar al constructor de la clase padre
        super(codigo, nombre);
        this.armadura = armadura;
        this.nivelTecnologia = nivelTecnologia;
    }

    public String getArmadura() {
        return this.armadura;
    }

    public int getNivelTecnologia() {
        return this.nivelTecnologia;
    }

    @Override
    public int calcularPoder() {
        return this.energia + this.nivelTecnologia;
    }

    // Añadir los datos tecnológicos a los datos comunes
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Armadura: " + this.armadura + "\n"
                + "Nivel de tecnología: " + this.nivelTecnologia + "\n"
                + "Poder: " + calcularPoder() + "\n";
    }
}