import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Creamos el equipo y el objeto de gestion
        Equipo equipo = new Equipo("Vengadores");
        GestionVengadores gestion = new GestionVengadores(equipo);
        int opcion;

        // Menu principal
        do {
            System.out.println("\nDAWVENGADORES");
            System.out.println("1. Registrar heroe tecnologico");
            System.out.println("2. Registrar heroe sobrenatural");
            System.out.println("3. Mostrar heroes");
            System.out.println("4. Buscar heroe");
            System.out.println("5. Realizar mision");
            System.out.println("6. Entrenar heroe");
            System.out.println("7. Eliminar heroe");
            System.out.println("8. Salir");
            System.out.println("9. Registrar HeroeBlindado");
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
                // Registrar heroe tecnologico o sobrenatural
                case 1:
                case 2:
                case 9: {
                    System.out.print("Codigo (V-0001): ");
                    String codigo = sc.nextLine().trim().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    if (opcion == 1 || opcion == 9) {
                        System.out.print("Armadura: ");
                    } else {
                        System.out.print("Habilidad: ");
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
                    // Creamos el objeto dependiendo del tipo de heroe
                    Superheroe h;
                    if (opcion == 9) {
                        System.out.print("Modelo de escudo: ");
                        String escudo = sc.nextLine().trim();
                        if (escudo.isEmpty()) {
                            System.out.println("Datos incorrectos.");
                            break;
                        }
                        h = new HeroeBlindado(codigo, nombre, dato, nivel, escudo);
                    } else if (opcion == 1) {
                        h = new HeroeTecnologico(codigo, nombre, dato, nivel);
                    } else {
                        h = new HeroeSobrenatural(codigo, nombre, dato, nivel);
                    }
                    if (gestion.registrarHeroe(h)) {
                        System.out.println("Heroe registrado correctamente.");
                    } else {
                        System.out.println("No se ha podido registrar el heroe.");
                    }
                    break;
                }
                // Mostrar todos los heroes
                case 3: {
                    System.out.println(gestion.mostrarHeroes());
                    break;
                }
                // Buscar heroe por su codigo
                case 4: {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    Superheroe h = gestion.buscarHeroe(codigo);
                    if (h != null) {
                        System.out.println(h.toString());
                    } else {
                        System.out.println("Heroe no encontrado.");
                    }
                    break;
                }
                // Realizar una mision o entrenar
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
                        resultado = gestion.realizarMision(codigo, cantidad);
                    } else {
                        resultado = gestion.entrenarHeroe(codigo, cantidad);
                    }
                    if (resultado) {
                        System.out.println("Operacion realizada correctamente.");
                    } else {
                        System.out.println("No se ha podido realizar la operacion.");
                    }
                    break;
                }
                // Eliminar heroe
                case 7: {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    if (gestion.eliminarHeroe(codigo)) {
                        System.out.println("Heroe eliminado correctamente.");
                    } else {
                        System.out.println("Heroe no encontrado.");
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
