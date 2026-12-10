package model;

public class CuentaBancaria {

    // Límites que comparten todas las cuentas
    private static final double SALDO_MINIMO = -50.0;
    private static final double LIMITE_HACIENDA = 3000.0;
    private static final int MAX_MOVIMIENTOS = 100;

    // El IBAN y el titular se fijan al crear la cuenta
    private final String iban;
    private final String titular;
    private double saldo;
    private final Movimiento[] movimientos;
    private int nMovimientosActuales;

    // La cuenta empieza con saldo cero y el historial vacío
    public CuentaBancaria(String iban, String titular) {
        this.iban = iban.toUpperCase();
        this.titular = titular;
        this.saldo = 0.0;
        this.movimientos = new Movimiento[MAX_MOVIMIENTOS];
        this.nMovimientosActuales = 0;
    }

    public String getIban() {
        return this.iban;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public int getnMovimientosActuales() {
        return this.nMovimientosActuales;
    }

    public static boolean validarIban(String iban) {
        if (iban == null || iban.length() != 24) {
            return false;
        }

        // Las dos primeras posiciones deben ser letras
        for (int i = 0; i < 2; i++) {
            char letra = iban.charAt(i);
            boolean mayuscula = letra >= 'A' && letra <= 'Z';
            boolean minuscula = letra >= 'a' && letra <= 'z';

            if (!mayuscula && !minuscula) {
                return false;
            }
        }

        // Las 22 posiciones restantes deben ser dígitos
        for (int i = 2; i < 24; i++) {
            char digito = iban.charAt(i);
            if (digito < '0' || digito > '9') {
                return false;
            }
        }

        return true;
    }

    // Actualizar el saldo solo si se puede guardar el ingreso
    public boolean ingresar(double cantidad) {
        if (cantidad > 0 && !historialLleno()) {
            this.saldo += cantidad;
            insertarMovimiento(new Movimiento("Ingreso", cantidad));
            mostrarAvisos(cantidad);
            return true;
        }

        return false;
    }

    public boolean retirar(double cantidad) {
        // Calcular cómo quedaría el saldo antes de modificarlo
        double saldoNuevo = this.saldo - cantidad;

        if (cantidad > 0 && saldoNuevo >= SALDO_MINIMO && !historialLleno()) {
            this.saldo = saldoNuevo;
            insertarMovimiento(new Movimiento("Retirada", cantidad));
            mostrarAvisos(cantidad);
            return true;
        }

        return false;
    }

    public boolean historialLleno() {
        return this.nMovimientosActuales == this.movimientos.length;
    }

    // Guardar el movimiento en la siguiente posición libre
    private void insertarMovimiento(Movimiento movimiento) {
        this.movimientos[this.nMovimientosActuales] = movimiento;
        this.nMovimientosActuales++;
    }

    // Comprobar los dos avisos después de realizar la operación
    private void mostrarAvisos(double cantidad) {
        if (this.saldo < 0) {
            System.out.println("AVISO: Saldo negativo");
        }

        if (cantidad > LIMITE_HACIENDA) {
            System.out.println("AVISO: Notificar a hacienda");
        }
    }

    public String infoCuentaBancaria() {
        return "IBAN: " + this.iban + "\n"
                + "Titular: " + this.titular + "\n"
                + "Saldo: " + this.saldo + " €\n";
    }

    public String infoMovimientosCuenta() {
        if (this.nMovimientosActuales == 0) {
            return "No hay movimientos registrados.\n";
        }

        // Recorrer solo las posiciones ocupadas del array
        String info = "";
        for (int i = 0; i < this.nMovimientosActuales; i++) {
            info += this.movimientos[i].mostrarInfoMovimiento() + "\n";
        }
        return info;
    }
}