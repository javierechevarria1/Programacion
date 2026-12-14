import Model.Movimiento;
import Model.Tipo;

public class CuentaBancaria {
    //Atributos
    private final String iban;
    private final String titular;
    private double saldo;
    private final Movimiento[] movimientos;

    private int numeroMovientos = 0;

    // Constantes que en el enunciado salen (*)
    private static final int Movimiento = 100;
    private static final int limiteSaldo = -50;
    private static final int maximoMovimiento = 3000;



    // Constructor
    public CuentaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;

        this.movimientos = new Movimiento[Movimiento];

    }

    // Metodo saldo ingresar
    public void ingreso(double cantidad) {
        if (cantidad > 0) { // Comprueba que la cantidad sea positiva
            if (numeroMovientos < Movimiento) { // Comprueba que quede espacio

                saldo = saldo + cantidad; // Realiza el ingreso

                // Crea y guarda el movimiento
                Movimiento movimiento = new Movimiento(Tipo.INGRESO, cantidad);
                movimientos[numeroMovientos] = movimiento;
                numeroMovientos++;

                if (saldo < 0) { // Comprueba si el saldo sigue siendo negativo
                    IO.println("AVISO: Saldo negativo");
                }

                if (cantidad > maximoMovimiento) { // Comprueba el importe
                    IO.println("AVISO: Notificar a hacienda");
                }

            } else { // Historial lleno
                IO.println("AVISO: Máximo de movimientos alcanzado");
            }
        } else { // Cantidad no válida
            IO.println("AVISO: La cantidad debe ser superior a cero");
        }
    }

    //Metodo saldo retirar
    public void retirada(double cantidad) {
        if (cantidad > 0) { // Comprueba que la cantidad sea positiva
            if (saldo - cantidad >= limiteSaldo) { // Comprueba el límite de saldo que es -50
                if (numeroMovientos < Movimiento ){
                    saldo = saldo - cantidad; // Realiza la retirada

                    Movimiento movimiento = new Movimiento(Tipo.RETIRADA, cantidad);
                    movimientos[numeroMovientos] = movimiento;
                    numeroMovientos++;
                }else {
                    IO.println("AVISO: Maximo de movimientos alcanzado");
                }

                if (saldo < 0) { // Comprueba si el saldo queda negativo
                    IO.println("AVISO: Saldo negativo");
                }
                if (cantidad > maximoMovimiento){ // Comprueba el importe de la retirada
                    IO.println("AVISO: Notificar a hacienda");
                }
            } else { // Se supera el límite permitido
                IO.println("AVISO: Se ha superado el limite de saldo negativo");
            }
        } else { // Cantidad no válida
            IO.println("AVISO: La cantidad debe ser superior a cero");
        }
    }

    //Getters
    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public Movimiento[] getMovimientos() {
        return movimientos;
    }

    //Metodo mostrarMovimientos para la opcion7 del menu
    public void mostrarMovimientos(){
        for (int i = 0; i < numeroMovientos; i++) {
            movimientos[i].mostrarInfoMovimiento();
        }
    }
}
