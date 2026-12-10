package DawZelda_HerenciaNiveles;

public class Mago extends Personaje {

    private String hechizo;
    private int nivelMagia;

    public Mago(String codigo, String nombre, String hechizo, int nivelMagia) {
        super(codigo, nombre);
        this.hechizo = hechizo;
        this.nivelMagia = nivelMagia;
    }

    public String getHechizo() {
        return this.hechizo;
    }

    public int getNivelMagia() {
        return this.nivelMagia;
    }

    // El nivel de magia cuenta el doble
    @Override
    public int calcularPoder() {
        return this.energia + this.nivelMagia * 2;
    }

    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Hechizo: " + this.hechizo + "\n"
                + "Nivel de magia: " + this.nivelMagia + "\n"
                + "Poder: " + calcularPoder() + "\n";
    }
}