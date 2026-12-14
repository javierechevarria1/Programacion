package Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimiento {
    // Atributos
    private final int id;
    private final LocalDateTime fecha;
    private final Tipo tipo;
    private final double cantidad;

    private static int contadorMovimiento = 0;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd//MM/yyyy");




    // Constructor
    public Movimiento(Tipo tipo, double cantidad) {
        this.id = contadorMovimiento;
        this.fecha = LocalDateTime.now();
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public void mostrarInfoMovimiento() {
        IO.println("ID " + id);
        IO.println("Fecha " + dtf);
        IO.println("Model.Tipo " + tipo);
        IO.println("Cantidad " + cantidad);
    }
}
