package DawVengadores;

import java.time.LocalDate;

public abstract class Superheroe {

    public static final int ENERGIA_MAXIMA = 100;

    // Datos comunes a todos los héroes
    protected final String codigo;
    protected String nombre;
    protected int energia;
    protected LocalDate fechaAlta;

    public Superheroe(String codigo, String nombre) {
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
    public boolean entrenar(int cantidad) {
        if (cantidad > 0 && cantidad <= ENERGIA_MAXIMA - this.energia) {
            this.energia += cantidad;
            return true;
        }
        return false;
    }

    // Gastar energía si el héroe tiene suficiente
    public boolean realizarMision(int cantidad) {
        if (cantidad > 0 && cantidad <= this.energia) {
            this.energia -= cantidad;
            return true;
        }
        return false;
    }

    // Cada tipo de héroe calcula su poder de forma distinta
    public abstract int calcularPoder();

    public String mostrarDatos() {
        return "Código: " + this.codigo + "\n"
                + "Nombre: " + this.nombre + "\n"
                + "Energía: " + this.energia + "\n"
                + "Fecha de alta: " + this.fechaAlta + "\n";
    }
}