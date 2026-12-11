import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion;

        // Adaptar al enunciado: opciones y datos que se piden
        do {
            System.out.println("\nLa alianza rebelde\n");
            System.out.println("1. Crear escuadrón.\n");
            System.out.println("2. Crear y Asignar piloto a un escuadrón.\n");
            System.out.println("3. Mostrar el número total de personal de la flota.\n");
            System.out.println("4. Mostrar información de un escuadrón (por código).\n");
            System.out.println("5. Mostrar información de todos los escuadrones.\n");
            System.out.println("6. Mostrar información de toda la flota.\n");
            System.out.println("7. Mostrar estadísticas de la flota.\n");
            System.out.println("8. Promocionar a un piloto (de entre todos los escuadrones y la reserva).\n");
            System.out.println("9. Mover un piloto a la reserva.\n");
            System.out.println("10. Salir de la aplicación.\n");
            System.out.print("Introduce una opción: \n");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Código (AL-042X): ");
                    String codigo = sc.nextLine().toUpperCase();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    break;

                case 2:

                    break;

                case 3:

                    break;

                case 4:

                    break;

                case 5:

                    break;

                case 6:

                    break;

                case 7:

                    break;

                case 8:

                    break;

                case 9:

                    break;

                case 10:
                    System.out.println("Adios.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
        } while (opcion != 10);

        sc.close();
    }
}

