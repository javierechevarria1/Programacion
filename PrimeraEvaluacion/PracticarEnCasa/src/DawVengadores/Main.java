package DawVengadores;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Equipo equipo = new Equipo("Vengadores");
        GestionVengadores gestion = new GestionVengadores(equipo);
        int opcion;

        // Repetir el menú hasta que se elija salir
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

                    System.out.print("Nivel de tecnología (1-100): ");
                    int nivelTecnologia = sc.nextInt();
                    sc.nextLine();

                    if (!GestionVengadores.tieneTexto(armadura)
                            || nivelTecnologia < 1 || nivelTecnologia > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        HeroeTecnologico tecnologico = new HeroeTecnologico(
                                codigoTecnologico, nombreTecnologico, armadura, nivelTecnologia);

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

                    System.out.print("Nivel de poder (1-100): ");
                    int nivelPoder = sc.nextInt();
                    sc.nextLine();

                    if (!GestionVengadores.tieneTexto(habilidad)
                            || nivelPoder < 1 || nivelPoder > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        HeroeSobrenatural sobrenatural = new HeroeSobrenatural(
                                codigoSobrenatural, nombreSobrenatural, habilidad, nivelPoder);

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
                    // Buscar un héroe por su código
                    System.out.print("Código: ");
                    String codigoBusqueda = sc.nextLine();
                    Superheroe heroeEncontrado = gestion.buscarHeroe(codigoBusqueda);

                    if (heroeEncontrado != null) {
                        System.out.print(heroeEncontrado.mostrarDatos());
                    } else {
                        System.out.println("Héroe no encontrado.");
                    }
                    break;

                case 5:
                    // Pedir la energía que se gastará en la misión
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
                    // Pedir la energía que se recuperará entrenando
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

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
        } while (opcion != 8);

        sc.close();
    }
}