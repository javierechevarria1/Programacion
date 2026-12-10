import java.util.Scanner;
import model.CuentaBancaria;

public class Dawbank {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String iban;
        String titular;
        boolean datosValidos;

        System.out.println("BIENVENIDO A DAWBANK");

        // Pedir los datos hasta que el IBAN y el titular sean válidos
        do {
            System.out.println("Introduce el IBAN (2 letras y 22 números):");
            iban = scan.nextLine();

            System.out.println("Introduce el nombre del titular:");
            titular = scan.nextLine();

            datosValidos = CuentaBancaria.validarIban(iban)
                    && validarTitular(titular);

            if (!datosValidos) {
                System.out.println("Error: IBAN incorrecto o titular vacío.");
            }
        } while (!datosValidos);

        CuentaBancaria cuenta = new CuentaBancaria(iban, titular);
        System.out.println("Cuenta bancaria creada con éxito.");

        // Repetir el menú hasta que el usuario elija salir
        int opcion;
        do {
            System.out.println("1. Datos de la cuenta");
            System.out.println("2. IBAN");
            System.out.println("3. Titular");
            System.out.println("4. Saldo");
            System.out.println("5. Ingreso");
            System.out.println("6. Retirada");
            System.out.println("7. Movimientos");
            System.out.println("8. Salir");
            System.out.println("Elige una opción:");

            opcion = scan.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print(cuenta.infoCuentaBancaria());
                    break;
                case 2:
                    System.out.println("IBAN: " + cuenta.getIban());
                    break;
                case 3:
                    System.out.println("Titular: " + cuenta.getTitular());
                    break;
                case 4:
                    System.out.println("Saldo: " + cuenta.getSaldo() + " €");
                    break;
                case 5:
                    // Pedir el importe solo si hay sitio en el historial
                    if (cuenta.historialLleno()) {
                        System.out.println("Error: el historial ya tiene 100 movimientos.");
                    } else {
                        System.out.println("Introduce la cantidad a ingresar:");
                        double ingreso = scan.nextDouble();

                        if (cuenta.ingresar(ingreso)) {
                            System.out.println("Ingreso realizado correctamente.");
                        } else {
                            System.out.println("Error: el ingreso debe ser mayor que 0.");
                        }
                    }
                    break;
                case 6:
                    // La cuenta comprueba si la retirada supera el límite de saldo
                    if (cuenta.historialLleno()) {
                        System.out.println("Error: el historial ya tiene 100 movimientos.");
                    } else {
                        System.out.println("Introduce la cantidad a retirar:");
                        double retirada = scan.nextDouble();

                        if (cuenta.retirar(retirada)) {
                            System.out.println("Retirada realizada correctamente.");
                        } else {
                            System.out.println("Error: cantidad inválida o saldo inferior a -50 €.");
                        }
                    }
                    break;
                case 7:
                    System.out.println("HISTORIAL DE MOVIMIENTOS");
                    System.out.print(cuenta.infoMovimientosCuenta());
                    break;
                case 8:
                    System.out.println("Adiós.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 8);

        scan.close();
    }

    // Comprobar que el titular contiene algo más que espacios o tabulaciones
    private static boolean validarTitular(String titular) {
        for (int i = 0; i < titular.length(); i++) {
            if (titular.charAt(i) != ' ' && titular.charAt(i) != '\t') {
                return true;
            }
        }
        return false;
    }
}