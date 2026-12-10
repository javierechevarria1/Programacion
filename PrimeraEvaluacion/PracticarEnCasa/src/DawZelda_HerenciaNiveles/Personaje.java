package DawZelda_HerenciaNiveles;

import java.time.LocalDate;

public abstract class Personaje {

    public static final int ENERGIA_MAXIMA = 100;

    // Datos comunes a todos los personajes
    protected final String codigo;
    protected String nombre;
    protected int energia;
    protected LocalDate fechaAlta;

    public Personaje(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.energia = ENERGIA_MAXIMA;
        this.fechaAlta = LocalDate.now();
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEnergia() {
        return this.energia;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Recuperar energía sin superar el máximo
    public boolean descansar(int cantidad) {
        if (cantidad > 0 && cantidad <= ENERGIA_MAXIMA - this.energia) {
            this.energia += cantidad;
            return true;
        }
        return false;
    }

    // Gastar energía solo si el personaje tiene suficiente
    public boolean combatir(int cantidad) {
        if (cantidad > 0 && cantidad <= this.energia) {
            this.energia -= cantidad;
            return true;
        }
        return false;
    }

    // Cada tipo de personaje calcula su poder
    public abstract int calcularPoder();

    public String mostrarDatos() {
        return "Código: " + this.codigo + "\n"
                + "Nombre: " + this.nombre + "\n"
                + "Energía: " + this.energia + "\n"
                + "Fecha de alta: " + this.fechaAlta + "\n";
    }
}