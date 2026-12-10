package DawVengadores_HerenciaNiveles;

public class HeroeTecnologico extends Superheroe {

    private String armadura;
    private int nivelTecnologia;

    public HeroeTecnologico(String codigo, String nombre, String armadura,
                            int nivelTecnologia) {
        // Inicializar los datos comunes con el constructor de Superheroe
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

    // Añadir la armadura y el nivel a los datos comunes
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Armadura: " + this.armadura + "\n"
                + "Nivel de tecnología: " + this.nivelTecnologia + "\n"
                + "Poder: " + calcularPoder() + "\n";
    }
}