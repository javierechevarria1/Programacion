import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Crear los objetos necesarios
        int opcion;

        // Menu principal
        do {
            // Escribir las opciones del enunciado
            System.out.print("Introduce una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            // Opciones del menu
            switch (opcion) {
                case 1:
                    // Registrar objeto de la primera clase hija
                    break;
                case 2:
                    // Registrar objeto de la segunda clase hija
                    break;
                case 3:
                    // Mostrar objetos
                    break;
                case 4:
                    // Buscar objeto
                    break;
                case 5:
                    // Realizar operacion
                    break;
                case 6:
                    // Eliminar objeto
                    break;
                case 8:
                    // Registrar objeto de la clase nieta
                    break;
                case 7:
                    // Salir
                    break;
                default:
                    // Opcion incorrecta
                    break;
            }
        } while (opcion != 7);
        sc.close();
    }
}
