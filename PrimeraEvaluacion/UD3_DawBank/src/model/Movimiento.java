package model;

import java.time.LocalDate;

public class Movimiento {

    // Contador compartido para dar un ID distinto a cada movimiento
    private static int contadorTotal = 1;

    private final int id;
    private final String fecha;
    private final String tipo;
    private final double cantidad;

    public Movimiento(String tipo, double cantidad) {
        this.id = contadorTotal;
        contadorTotal++;

        // Obtener el día, el mes y el año de la fecha actual
        LocalDate hoy = LocalDate.now();
        int dia = hoy.getDayOfMonth();
        int mes = hoy.getMonthValue();
        int año = hoy.getYear();

        String textoDia = "" + dia;
        String textoMes = "" + mes;

        // Añadir un cero delante si el día o el mes tiene una sola cifra
        if (dia < 10) {
            textoDia = "0" + textoDia;
        }
        if (mes < 10) {
            textoMes = "0" + textoMes;
        }

        this.fecha = textoDia + "/" + textoMes + "/" + año;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public int getId() {
        return this.id;
    }

    public String getFecha() {
        return this.fecha;
    }

    public String getTipo() {
        return this.tipo;
    }

    public double getCantidad() {
        return this.cantidad;
    }

    // Preparar el texto que se muestra en el historial
    public String mostrarInfoMovimiento() {
        return "ID: " + this.id + "\n"
                + "Fecha: " + this.fecha + "\n"
                + "Tipo: " + this.tipo + "\n"
                + "Cantidad: " + this.cantidad + " €\n";
    }
}