package DawZelda_HerenciaNiveles;

public class Caballero extends Guerrero {

    private String tipoEscudo;

    public Caballero(String codigo, String nombre, String arma,
                     int nivelFuerza, String tipoEscudo) {
        // El constructor de Guerrero guarda el arma y la fuerza
        super(codigo, nombre, arma, nivelFuerza);
        this.tipoEscudo = tipoEscudo;
    }

    public String getTipoEscudo() {
        return this.tipoEscudo;
    }

    // Sumar 10 al poder que calcula Guerrero
    @Override
    public int calcularPoder() {
        return super.calcularPoder() + 10;
    }

    // Añadir el escudo a los datos heredados
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos() + "Tipo de escudo: " + this.tipoEscudo + "\n";
    }
}