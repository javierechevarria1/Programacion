package DawVengadores_HerenciaNiveles;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Equipo equipo = new Equipo("Vengadores");
        GestionVengadores gestion = new GestionVengadores(equipo);
        int opcion;

        // Repetir el menú hasta elegir Salir
        do {
            System.out.println("\nDAWVENGADORES");
            System.out.println("1. Registrar héroe tecnológico");
            System.out.println("2. Registrar héroe sobrenatural");
            System.out.println("3. Mostrar héroes");
            System.out.println("4. Buscar héroe");
            System.out.println("5. Realizar misión");
            System.out.println("6. Entrenar héroe");
            System.out.println("7. Eliminar héroe");
            System.out.println("8. Salir");
            System.out.println("9. Registrar héroe blindado");
            System.out.print("Introduce una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea

            switch (opcion) {
                case 1:
                    // Pedir los datos del héroe tecnológico
                    System.out.print("Código (V-0001): ");
                    String codigoTecnologico = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreTecnologico = sc.nextLine();
                    System.out.print("Armadura: ");
                    String armadura = sc.nextLine();
                    System.out.print("Nivel (1-100): ");
                    int nivelTecnologico = sc.nextInt();
                    sc.nextLine();

                    if (!GestionVengadores.tieneTexto(armadura)
                            || nivelTecnologico < 1 || nivelTecnologico > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        HeroeTecnologico tecnologico = new HeroeTecnologico(
                                codigoTecnologico, nombreTecnologico, armadura, nivelTecnologico);

                        if (gestion.registrarHeroe(tecnologico)) {
                            System.out.println("Héroe registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el héroe.");
                        }
                    }
                    break;

                case 2:
                    // Pedir los datos del héroe sobrenatural
                    System.out.print("Código (V-0001): ");
                    String codigoSobrenatural = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreSobrenatural = sc.nextLine();
                    System.out.print("Habilidad: ");
                    String habilidad = sc.nextLine();
                    System.out.print("Nivel (1-100): ");
                    int nivelSobrenatural = sc.nextInt();
                    sc.nextLine();

                    if (!GestionVengadores.tieneTexto(habilidad)
                            || nivelSobrenatural < 1 || nivelSobrenatural > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        HeroeSobrenatural sobrenatural = new HeroeSobrenatural(
                                codigoSobrenatural, nombreSobrenatural, habilidad, nivelSobrenatural);

                        if (gestion.registrarHeroe(sobrenatural)) {
                            System.out.println("Héroe registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el héroe.");
                        }
                    }
                    break;

                case 3:
                    System.out.println(gestion.mostrarHeroes());
                    break;

                case 4:
                    System.out.print("Código: ");
                    String codigoBusqueda = sc.nextLine();
                    Superheroe encontrado = gestion.buscarHeroe(codigoBusqueda);

                    if (encontrado != null) {
                        System.out.print(encontrado.mostrarDatos());
                    } else {
                        System.out.println("Héroe no encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Código: ");
                    String codigoMision = sc.nextLine();
                    System.out.print("Cantidad de energía: ");
                    int energiaMision = sc.nextInt();
                    sc.nextLine();

                    if (gestion.realizarMision(codigoMision, energiaMision)) {
                        System.out.println("Misión realizada correctamente.");
                    } else {
                        System.out.println("No se ha podido realizar la misión.");
                    }
                    break;

                case 6:
                    System.out.print("Código: ");
                    String codigoEntrenamiento = sc.nextLine();
                    System.out.print("Cantidad de energía: ");
                    int energiaEntrenamiento = sc.nextInt();
                    sc.nextLine();

                    if (gestion.entrenarHeroe(codigoEntrenamiento, energiaEntrenamiento)) {
                        System.out.println("Entrenamiento realizado correctamente.");
                    } else {
                        System.out.println("No se ha podido entrenar al héroe.");
                    }
                    break;

                case 7:
                    System.out.print("Código: ");
                    String codigoEliminar = sc.nextLine();

                    if (gestion.eliminarHeroe(codigoEliminar)) {
                        System.out.println("Héroe eliminado correctamente.");
                    } else {
                        System.out.println("Héroe no encontrado.");
                    }
                    break;

                case 8:
                    System.out.println("Hasta pronto.");
                    break;

                case 9:
                    // El blindado tiene armadura y también un escudo
                    System.out.print("Código (V-0001): ");
                    String codigoBlindado = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreBlindado = sc.nextLine();
                    System.out.print("Armadura: ");
                    String armaduraBlindado = sc.nextLine();
                    System.out.print("Nivel (1-100): ");
                    int nivelBlindado = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Modelo de escudo: ");
                    String escudo = sc.nextLine();

                    if (!GestionVengadores.tieneTexto(armaduraBlindado)
                            || !GestionVengadores.tieneTexto(escudo)
                            || nivelBlindado < 1 || nivelBlindado > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        HeroeBlindado blindado = new HeroeBlindado(
                                codigoBlindado, nombreBlindado, armaduraBlindado, nivelBlindado, escudo);

                        if (gestion.registrarHeroe(blindado)) {
                            System.out.println("Héroe registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el héroe.");
                        }
                    }
                    break;

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
        } while (opcion != 8);

        sc.close();
    }
}