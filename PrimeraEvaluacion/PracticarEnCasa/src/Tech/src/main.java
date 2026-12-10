import java.time.LocalDate;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre de la aldea: ");
        String nombreAldea = sc.nextLine();
        System.out.print("Nombre del kage: ");
        String kage = sc.nextLine();

        String codigoAldea;
        do {
            System.out.print("Código de la aldea (ABCDE12345): ");
            codigoAldea = sc.nextLine().toUpperCase();

            if (!codigoValido(codigoAldea, 5, 5)) {
                System.out.println("Código incorrecto.");
            }
        } while (!codigoValido(codigoAldea, 5, 5));

        Aldea aldea = new Aldea(nombreAldea, kage, codigoAldea);
        String opcion;

        // Repetir el menú hasta elegir Salir
        do {
            System.out.println("\nKONOHATECH");
            System.out.println("1. Crear equipo");
            System.out.println("2. Registrar ninja en un equipo");
            System.out.println("3. Mostrar el número de ninjas de la aldea");
            System.out.println("4. Mostrar información de un equipo");
            System.out.println("5. Mostrar todos los equipos");
            System.out.println("6. Mostrar información de toda la aldea");
            System.out.println("7. Calcular estadísticas de la aldea");
            System.out.println("8. Cambiar ninja de equipo");
            System.out.println("9. Eliminar ninja de la aldea");
            System.out.println("10. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Nombre del equipo: ");
                    String nombreEquipo = sc.nextLine();
                    System.out.print("Código del equipo (AB1234567): ");
                    String codigoEquipo = sc.nextLine().toUpperCase();
                    System.out.print("Nombre del sensei: ");
                    String sensei = sc.nextLine();

                    if (!codigoValido(codigoEquipo, 2, 7)) {
                        System.out.println("Código de equipo incorrecto.");
                    } else {
                        Equipo equipo = new Equipo(nombreEquipo, codigoEquipo, sensei);

                        if (aldea.registrarEquipo(equipo)) {
                            System.out.println("Equipo registrado.");
                        } else {
                            System.out.println("El código ya existe o la aldea está llena.");
                        }
                    }
                    break;

                case "2":
                    // Comprobar el equipo antes de pedir los datos del ninja
                    System.out.print("Código del equipo: ");
                    String codigoRegistro = sc.nextLine();

                    if (aldea.buscarEquipo(codigoRegistro) == null) {
                        System.out.println("Equipo no encontrado.");
                        break;
                    }

                    System.out.print("Nombre del ninja: ");
                    String nombreNinja = sc.nextLine();
                    System.out.print("Dirección: ");
                    String direccion = sc.nextLine();
                    System.out.print("DNI: ");
                    String dni = sc.nextLine().toUpperCase();

                    if (!dniValido(dni)) {
                        System.out.println("El DNI debe tener ocho números y una letra.");
                        break;
                    }

                    System.out.print("Año de nacimiento: ");
                    int año = sc.nextInt();
                    System.out.print("Mes de nacimiento: ");
                    int mes = sc.nextInt();
                    System.out.print("Día de nacimiento: ");
                    int dia = sc.nextInt();
                    sc.nextLine();

                    if (!fechaValida(año, mes, dia)) {
                        System.out.println("Fecha de nacimiento incorrecta.");
                        break;
                    }

                    LocalDate fechaNacimiento = LocalDate.of(año, mes, dia);

                    Chakra[] chakras = Chakra.values();
                    for (int i = 0; i < chakras.length; i++) {
                        System.out.println((i + 1) + ". " + chakras[i]);
                    }

                    System.out.print("Elige el chakra: ");
                    int opcionChakra = sc.nextInt();
                    sc.nextLine();

                    if (opcionChakra < 1 || opcionChakra > chakras.length) {
                        System.out.println("Chakra incorrecto.");
                        break;
                    }

                    Rango[] rangos = Rango.values();
                    for (int i = 0; i < rangos.length; i++) {
                        System.out.println((i + 1) + ". " + rangos[i]);
                    }

                    System.out.print("Elige el rango: ");
                    int opcionRango = sc.nextInt();
                    sc.nextLine();

                    if (opcionRango < 1 || opcionRango > rangos.length) {
                        System.out.println("Rango incorrecto.");
                        break;
                    }

                    System.out.print("Técnica secreta: ");
                    String tecnica = sc.nextLine();
                    System.out.print("Ataque: ");
                    double ataque = sc.nextDouble();
                    System.out.print("Defensa: ");
                    double defensa = sc.nextDouble();
                    sc.nextLine();

                    Ninja ninja = new Ninja(nombreNinja, direccion, dni, fechaNacimiento,
                            chakras[opcionChakra - 1], rangos[opcionRango - 1],
                            tecnica, ataque, defensa);

                    if (aldea.registrarNinja(ninja, codigoRegistro)) {
                        System.out.println("Ninja registrado.");
                    } else {
                        System.out.println("El DNI ya existe o el equipo está lleno.");
                    }
                    break;

                case "3":
                    System.out.println("Ninjas en la aldea: " + aldea.numeroNinjas());
                    break;

                case "4":
                    System.out.print("Código del equipo: ");
                    String codigoBusqueda = sc.nextLine();
                    Equipo encontrado = aldea.buscarEquipo(codigoBusqueda);

                    if (encontrado != null) {
                        System.out.print(encontrado.informacionEquipo());
                    } else {
                        System.out.println("Equipo no encontrado.");
                    }
                    break;

                case "5":
                    System.out.println(aldea.mostrarEquipos());
                    break;

                case "6":
                    System.out.print(aldea.informacionAldea());
                    System.out.println(aldea.mostrarEquipos());
                    break;

                case "7":
                    System.out.println(aldea.estadisticas());
                    break;

                case "8":
                    System.out.print("DNI del ninja: ");
                    String dniCambio = sc.nextLine();
                    System.out.print("Código del equipo de destino: ");
                    String codigoDestino = sc.nextLine();

                    if (aldea.cambiarNinja(dniCambio, codigoDestino)) {
                        System.out.println("Ninja cambiado de equipo.");
                    } else {
                        System.out.println("No se ha podido cambiar al ninja de equipo.");
                    }
                    break;

                case "9":
                    System.out.print("DNI del ninja: ");
                    String dniBaja = sc.nextLine();

                    if (aldea.eliminarNinja(dniBaja)) {
                        System.out.println("Ninja eliminado.");
                    } else {
                        System.out.println("Ninja no encontrado.");
                    }
                    break;

                case "10":
                    System.out.println("Adiós.");
                    break;

                default:
                    System.out.println("Selecciona una opción del 1 al 10.");
                    break;
            }
        } while (!opcion.equals("10"));

        sc.close();
    }

    // Los códigos de aldea y equipo empiezan por letras y acaban en números
    private static boolean codigoValido(String codigo, int letras, int numeros) {
        if (codigo.length() != letras + numeros) {
            return false;
        }

        for (int i = 0; i < letras; i++) {
            char letra = codigo.charAt(i);
            if (letra < 'A' || letra > 'Z') {
                return false;
            }
        }

        for (int i = letras; i < codigo.length(); i++) {
            char numero = codigo.charAt(i);
            if (numero < '0' || numero > '9') {
                return false;
            }
        }

        return true;
    }

    // Comprobar el formato del DNI, como en la solución de Óscar
    private static boolean dniValido(String dni) {
        if (dni.length() != 9) {
            return false;
        }

        for (int i = 0; i < 8; i++) {
            char numero = dni.charAt(i);
            if (numero < '0' || numero > '9') {
                return false;
            }
        }

        char letra = dni.charAt(8);
        return letra >= 'A' && letra <= 'Z';
    }

    // Validar el día y el mes antes de crear el LocalDate
    private static boolean fechaValida(int año, int mes, int dia) {
        if (año < 1 || año > 9999 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (año % 400 == 0 || (año % 4 == 0 && año % 100 != 0)) {
            diasPorMes[1] = 29;
        }

        return dia <= diasPorMes[mes - 1];
    }
}