import java.time.LocalDate;
import java.util.Scanner;

public class GestionVideoDaw {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VideoDaw[] videoclubes = new VideoDaw[10];
        int numVideoclubes = 0;
        int opcion;

        // Repetir el menú hasta elegir Salir
        do {
            System.out.println("\nVIDEODAW");
            System.out.println("1. Crear y registrar videoclub");
            System.out.println("2. Registrar película");
            System.out.println("3. Crear y registrar cliente");
            System.out.println("4. Alquilar película");
            System.out.println("5. Devolver película");
            System.out.println("6. Dar de baja cliente");
            System.out.println("7. Dar de baja película");
            System.out.println("8. Salir");
            System.out.print("Introduce una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea

            VideoDaw videoclub = null;

            // Elegir el videoclub para las opciones 2 a 7
            if (opcion >= 2 && opcion <= 7) {
                if (numVideoclubes == 0) {
                    System.out.println("Primero debes registrar un videoclub.");
                } else {
                    System.out.print("CIF del videoclub: ");
                    String cifBusqueda = sc.nextLine();
                    videoclub = buscarVideoclub(videoclubes, numVideoclubes, cifBusqueda);

                    if (videoclub == null) {
                        System.out.println("Videoclub no encontrado.");
                    }
                }
            }

            if (opcion < 2 || opcion > 7 || videoclub != null) {
                switch (opcion) {
                    case 1:
                        System.out.print("CIF: ");
                        String cif = sc.nextLine().toUpperCase();
                        System.out.print("Dirección: ");
                        String direccionClub = sc.nextLine();

                        if (!VideoDaw.validarCif(cif) || !VideoDaw.tieneTexto(direccionClub)) {
                            System.out.println("CIF o dirección incorrectos.");
                        } else if (buscarVideoclub(videoclubes, numVideoclubes, cif) != null) {
                            System.out.println("Ya hay un videoclub con ese CIF.");
                        } else if (numVideoclubes == videoclubes.length) {
                            System.out.println("No hay sitio para más videoclubes.");
                        } else {
                            VideoDaw nuevo = new VideoDaw(cif, direccionClub, LocalDate.now());
                            videoclubes[numVideoclubes] = nuevo;
                            numVideoclubes++;
                            System.out.println("Videoclub registrado.");
                            System.out.print(nuevo.mostrarInfoVideoClub());
                        }
                        break;

                    case 2:
                        // El código se genera al crear la película
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();

                        Genero[] generos = Genero.values();
                        for (int i = 0; i < generos.length; i++) {
                            System.out.println((i + 1) + ". " + generos[i]);
                        }

                        System.out.print("Elige el género: ");
                        int opcionGenero = sc.nextInt();
                        sc.nextLine();

                        if (!VideoDaw.tieneTexto(titulo)
                                || opcionGenero < 1 || opcionGenero > generos.length) {
                            System.out.println("Título o género incorrectos.");
                        } else {
                            Pelicula pelicula = new Pelicula(
                                    titulo, generos[opcionGenero - 1], LocalDate.now());

                            if (videoclub.registrarPelicula(pelicula)) {
                                System.out.println("Película registrada: " + pelicula.getCodigo());
                            } else {
                                System.out.println("No se ha podido registrar la película.");
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("DNI: ");
                        String dni = sc.nextLine();
                        System.out.print("Dirección: ");
                        String direccionCliente = sc.nextLine();

                        System.out.print("Año de nacimiento: ");
                        int año = sc.nextInt();
                        System.out.print("Mes de nacimiento: ");
                        int mes = sc.nextInt();
                        System.out.print("Día de nacimiento: ");
                        int dia = sc.nextInt();
                        sc.nextLine();

                        if (!Cliente.validarDni(dni)) {
                            System.out.println("DNI incorrecto.");
                        } else if (!VideoDaw.tieneTexto(nombre)
                                || !VideoDaw.tieneTexto(direccionCliente)) {
                            System.out.println("El nombre y la dirección son obligatorios.");
                        } else if (!validarFecha(año, mes, dia)) {
                            System.out.println("Fecha de nacimiento incorrecta.");
                        } else {
                            LocalDate nacimiento = LocalDate.of(año, mes, dia);

                            if (!Cliente.esMayorDeEdad(nacimiento)) {
                                System.out.println("El cliente debe ser mayor de edad.");
                            } else if (videoclub.buscarCliente(dni) != null) {
                                System.out.println("El cliente ya está registrado.");
                            } else {
                                Cliente cliente = new Cliente(
                                        nombre, dni, direccionCliente, nacimiento);

                                if (videoclub.registrarCliente(cliente)) {
                                    System.out.println("Cliente registrado: " + cliente.getNumSocio());
                                } else {
                                    System.out.println("No se ha podido registrar al cliente.");
                                }
                            }
                        }
                        break;

                    case 4:
                        System.out.println(videoclub.mostrarPeliculasRegistradas());
                        System.out.print("Código de película: ");
                        String codigoAlquiler = sc.nextLine();

                        System.out.println(videoclub.mostrarClientesRegistrados());
                        System.out.print("DNI del cliente: ");
                        String dniAlquiler = sc.nextLine();

                        Pelicula peliculaAlquiler = videoclub.buscarPelicula(codigoAlquiler);
                        Cliente clienteAlquiler = videoclub.buscarCliente(dniAlquiler);

                        if (videoclub.alquilarPelicula(peliculaAlquiler, clienteAlquiler)) {
                            System.out.println("Película alquilada.");
                        } else {
                            System.out.println("No se ha podido alquilar la película.");
                        }
                        break;

                    case 5:
                        System.out.print("Código de película: ");
                        String codigoDevolucion = sc.nextLine();
                        System.out.print("DNI del cliente: ");
                        String dniDevolucion = sc.nextLine();

                        Pelicula peliculaDevuelta = videoclub.buscarPelicula(codigoDevolucion);
                        Cliente clienteDevolucion = videoclub.buscarCliente(dniDevolucion);

                        if (videoclub.devolverPelicula(peliculaDevuelta, clienteDevolucion)) {
                            System.out.println("Película devuelta.");
                            System.out.println("Últimas películas alquiladas:");
                            System.out.print(clienteDevolucion.mostrarPeliculasAlquiladas());
                        } else {
                            System.out.println("No se ha podido devolver la película.");
                        }
                        break;

                    case 6:
                        System.out.println(videoclub.mostrarClientesRegistrados());
                        System.out.print("DNI del cliente: ");
                        String dniBaja = sc.nextLine();
                        Cliente clienteBaja = videoclub.buscarCliente(dniBaja);

                        if (videoclub.darBajaCliente(clienteBaja)) {
                            System.out.println("Cliente dado de baja.");
                        } else {
                            System.out.println("No se ha podido dar de baja al cliente.");
                        }
                        break;

                    case 7:
                        System.out.println(videoclub.mostrarPeliculasRegistradas());
                        System.out.print("Código de película: ");
                        String codigoBaja = sc.nextLine();
                        Pelicula peliculaBaja = videoclub.buscarPelicula(codigoBaja);

                        if (videoclub.darBajaPelicula(peliculaBaja)) {
                            System.out.println("Película dada de baja.");
                        } else {
                            System.out.println("No se ha podido dar de baja la película.");
                        }
                        break;

                    case 8:
                        System.out.println("Adiós.");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                        break;
                }
            }
        } while (opcion != 8);

        sc.close();
    }

    private static VideoDaw buscarVideoclub(VideoDaw[] videoclubes, int cantidad, String cif) {
        for (int i = 0; i < cantidad; i++) {
            if (videoclubes[i].getCif().equalsIgnoreCase(cif)) {
                return videoclubes[i];
            }
        }
        return null;
    }

    // Comprobar la fecha antes de usar LocalDate.of()
    private static boolean validarFecha(int año, int mes, int dia) {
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