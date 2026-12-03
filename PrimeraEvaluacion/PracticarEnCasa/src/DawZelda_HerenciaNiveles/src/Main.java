import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Creamos el grupo y el objeto de gestion
        Grupo grupo = new Grupo("Hyrule");
        GestionZelda gestion = new GestionZelda(grupo);
        int opcion;

        // Menu principal
        do {
            System.out.println("\nDAWZELDA");
            System.out.println("1. Registrar guerrero");
            System.out.println("2. Registrar mago");
            System.out.println("3. Mostrar personajes");
            System.out.println("4. Buscar personaje");
            System.out.println("5. Realizar mision");
            System.out.println("6. Descansar personaje");
            System.out.println("7. Eliminar personaje");
            System.out.println("8. Salir");
            System.out.println("9. Registrar Caballero");
            System.out.print("Introduce una opcion: ");
            // Comprobar que se introduce un numero
            if (!sc.hasNextInt()) {
                sc.nextLine();
                opcion = 0;
                System.out.println("Opcion incorrecta.");
                continue;
            }
            opcion = sc.nextInt();
            sc.nextLine();

            // Opciones del menu
            switch (opcion) {
                // Registrar guerrero o sobrenatural
                case 1:
                case 2:
                case 9: {
                    System.out.print("Codigo (Z-0001): ");
                    String codigo = sc.nextLine().trim().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    if (opcion == 1 || opcion == 9) {
                        System.out.print("Arma: ");
                    } else {
                        System.out.print("Hechizo: ");
                    }
                    String dato = sc.nextLine().trim();
                    System.out.print("Nivel (1-100): ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Nivel incorrecto.");
                        break;
                    }
                    int nivel = sc.nextInt();
                    sc.nextLine();
                    if (dato.isEmpty() || nivel < 1 || nivel > 100) {
                        System.out.println("Datos incorrectos.");
                        break;
                    }
                    // Creamos el objeto dependiendo del tipo de personaje
                    Personaje h;
                    if (opcion == 9) {
                        System.out.print("Tipo de escudo: ");
                        String escudo = sc.nextLine().trim();
                        if (escudo.isEmpty()) {
                            System.out.println("Datos incorrectos.");
                            break;
                        }
                        h = new Caballero(codigo, nombre, dato, nivel, escudo);
                    } else if (opcion == 1) {
                        h = new Guerrero(codigo, nombre, dato, nivel);
                    } else {
                        h = new Mago(codigo, nombre, dato, nivel);
                    }
                    if (gestion.registrarPersonaje(h)) {
                        System.out.println("Personaje registrado correctamente.");
                    } else {
                        System.out.println("No se ha podido registrar el personaje.");
                    }
                    break;
                }
                // Mostrar todos los personajes
                case 3: {
                    System.out.println(gestion.mostrarPersonajes());
                    break;
                }
                // Buscar personaje por su codigo
                case 4: {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    Personaje h = gestion.buscarPersonaje(codigo);
                    if (h != null) {
                        System.out.println(h.toString());
                    } else {
                        System.out.println("Personaje no encontrado.");
                    }
                    break;
                }
                // Combatir o descansar
                case 5:
                case 6: {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    System.out.print("Cantidad de energia: ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Cantidad incorrecta.");
                        break;
                    }
                    int cantidad = sc.nextInt();
                    sc.nextLine();
                    boolean resultado;
                    if (opcion == 5) {
                        resultado = gestion.combatir(codigo, cantidad);
                    } else {
                        resultado = gestion.descansarPersonaje(codigo, cantidad);
                    }
                    if (resultado) {
                        System.out.println("Operacion realizada correctamente.");
                    } else {
                        System.out.println("No se ha podido realizar la operacion.");
                    }
                    break;
                }
                // Eliminar personaje
                case 7: {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    if (gestion.eliminarPersonaje(codigo)) {
                        System.out.println("Personaje eliminado correctamente.");
                    } else {
                        System.out.println("Personaje no encontrado.");
                    }
                    break;
                }
                // Salir del programa
                case 8:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 8);
        sc.close();
    }
}
