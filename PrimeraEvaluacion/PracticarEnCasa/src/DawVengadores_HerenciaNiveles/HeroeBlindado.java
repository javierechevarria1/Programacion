package DawVengadores_HerenciaNiveles;

public class HeroeBlindado extends HeroeTecnologico {

    private String modeloEscudo;

    public HeroeBlindado(String codigo, String nombre, String armadura,
                         int nivelTecnologia, String modeloEscudo) {
        // El tecnológico se encarga de los datos de la armadura
        super(codigo, nombre, armadura, nivelTecnologia);
        this.modeloEscudo = modeloEscudo;
    }

    public String getModeloEscudo() {
        return this.modeloEscudo;
    }

    // Sumar 10 al poder que calcula la clase padre
    @Override
    public int calcularPoder() {
        return super.calcularPoder() + 10;
    }

    // Añadir el escudo a los datos que ya muestra el tecnológico
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()
                + "Modelo de escudo: " + this.modeloEscudo + "\n";
    }
}