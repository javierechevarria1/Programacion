import java.time.LocalDate;

public class Persona {

    private final String nombre;
    private final String direccion;
    private final String dni;
    private final LocalDate fechaNacimiento;

    public Persona(String nombre, String direccion, String dni, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDni() {
        return this.dni;
    }

    // Datos comunes que también mostrará Ninja
    public String informacionPersona() {
        return "Nombre: " + this.nombre + "\n"
                + "Dirección: " + this.direccion + "\n"
                + "DNI: " + this.dni + "\n"
                + "Fecha de nacimiento: " + this.fechaNacimiento + "\n";
    }
}