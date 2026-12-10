package DawZelda_HerenciaNiveles;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Grupo grupo = new Grupo("Hyrule");
        GestionZelda gestion = new GestionZelda(grupo);
        int opcion;

        // Repetir el menú hasta elegir Salir
        do {
            System.out.println("\nDAWZELDA");
            System.out.println("1. Registrar guerrero");
            System.out.println("2. Registrar mago");
            System.out.println("3. Mostrar personajes");
            System.out.println("4. Buscar personaje");
            System.out.println("5. Combatir");
            System.out.println("6. Descansar personaje");
            System.out.println("7. Eliminar personaje");
            System.out.println("8. Salir");
            System.out.println("9. Registrar caballero");
            System.out.print("Introduce una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea

            switch (opcion) {
                case 1:
                    // Pedir los datos del guerrero
                    System.out.print("Código (Z-0001): ");
                    String codigoGuerrero = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreGuerrero = sc.nextLine();
                    System.out.print("Arma: ");
                    String arma = sc.nextLine();
                    System.out.print("Nivel de fuerza (1-100): ");
                    int nivelFuerza = sc.nextInt();
                    sc.nextLine();

                    if (!GestionZelda.tieneTexto(arma)
                            || nivelFuerza < 1 || nivelFuerza > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        Guerrero guerrero = new Guerrero(
                                codigoGuerrero, nombreGuerrero, arma, nivelFuerza);

                        if (gestion.registrarPersonaje(guerrero)) {
                            System.out.println("Personaje registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el personaje.");
                        }
                    }
                    break;

                case 2:
                    // Pedir los datos del mago
                    System.out.print("Código (Z-0001): ");
                    String codigoMago = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreMago = sc.nextLine();
                    System.out.print("Hechizo: ");
                    String hechizo = sc.nextLine();
                    System.out.print("Nivel de magia (1-100): ");
                    int nivelMagia = sc.nextInt();
                    sc.nextLine();

                    if (!GestionZelda.tieneTexto(hechizo)
                            || nivelMagia < 1 || nivelMagia > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        Mago mago = new Mago(codigoMago, nombreMago, hechizo, nivelMagia);

                        if (gestion.registrarPersonaje(mago)) {
                            System.out.println("Personaje registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el personaje.");
                        }
                    }
                    break;

                case 3:
                    System.out.println(gestion.mostrarPersonajes());
                    break;

                case 4:
                    System.out.print("Código: ");
                    String codigoBusqueda = sc.nextLine();
                    Personaje encontrado = gestion.buscarPersonaje(codigoBusqueda);

                    if (encontrado != null) {
                        System.out.print(encontrado.mostrarDatos());
                    } else {
                        System.out.println("Personaje no encontrado.");
                    }
                    break;

                case 5:
                    // Pedir la energía que se gastará en el combate
                    System.out.print("Código: ");
                    String codigoCombate = sc.nextLine();
                    System.out.print("Cantidad de energía: ");
                    int energiaCombate = sc.nextInt();
                    sc.nextLine();

                    if (gestion.combatir(codigoCombate, energiaCombate)) {
                        System.out.println("Combate realizado correctamente.");
                    } else {
                        System.out.println("No se ha podido combatir.");
                    }
                    break;

                case 6:
                    // Pedir la energía que se recuperará al descansar
                    System.out.print("Código: ");
                    String codigoDescanso = sc.nextLine();
                    System.out.print("Cantidad de energía: ");
                    int energiaDescanso = sc.nextInt();
                    sc.nextLine();

                    if (gestion.descansarPersonaje(codigoDescanso, energiaDescanso)) {
                        System.out.println("El personaje ha descansado.");
                    } else {
                        System.out.println("El personaje no ha podido descansar.");
                    }
                    break;

                case 7:
                    System.out.print("Código: ");
                    String codigoEliminar = sc.nextLine();

                    if (gestion.eliminarPersonaje(codigoEliminar)) {
                        System.out.println("Personaje eliminado correctamente.");
                    } else {
                        System.out.println("Personaje no encontrado.");
                    }
                    break;

                case 8:
                    System.out.println("Hasta pronto.");
                    break;

                case 9:
                    // Pedir el arma, la fuerza y el escudo del caballero
                    System.out.print("Código (Z-0001): ");
                    String codigoCaballero = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombreCaballero = sc.nextLine();
                    System.out.print("Arma: ");
                    String armaCaballero = sc.nextLine();
                    System.out.print("Nivel de fuerza (1-100): ");
                    int nivelCaballero = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tipo de escudo: ");
                    String escudo = sc.nextLine();

                    if (!GestionZelda.tieneTexto(armaCaballero)
                            || !GestionZelda.tieneTexto(escudo)
                            || nivelCaballero < 1 || nivelCaballero > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        Caballero caballero = new Caballero(
                                codigoCaballero, nombreCaballero, armaCaballero,
                                nivelCaballero, escudo);

                        if (gestion.registrarPersonaje(caballero)) {
                            System.out.println("Personaje registrado correctamente.");
                        } else {
                            System.out.println("No se ha podido registrar el personaje.");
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