package Plantilla_HerenciaNiveles;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coleccion coleccion = new Coleccion();
        Gestion gestion = new Gestion(coleccion);
        int opcion;

        // Adaptar al enunciado: opciones y datos que se piden
        do {
            System.out.println("\nMENÚ");
            System.out.println("1. Registrar objeto de tipo 1");
            System.out.println("2. Registrar objeto de tipo 2");
            System.out.println("3. Mostrar objetos");
            System.out.println("4. Buscar objeto");
            System.out.println("5. Realizar operación");
            System.out.println("6. Eliminar objeto");
            System.out.println("7. Salir");
            System.out.println("8. Registrar objeto de la clase nieta");
            System.out.print("Introduce una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el salto de línea

            switch (opcion) {
                case 1:
                    // Pedir los datos del primer tipo
                    System.out.print("Código: ");
                    String codigo1 = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre1 = sc.nextLine();
                    System.out.print("Detalle: ");
                    String detalle1 = sc.nextLine();
                    System.out.print("Valor (1-100): ");
                    int valor1 = sc.nextInt();
                    sc.nextLine();

                    if (!Gestion.tieneTexto(detalle1) || valor1 < 1 || valor1 > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        ClaseHija1 objeto1 = new ClaseHija1(codigo1, nombre1, detalle1, valor1);
                        if (gestion.registrar(objeto1)) {
                            System.out.println("Objeto registrado.");
                        } else {
                            System.out.println("No se ha podido registrar el objeto.");
                        }
                    }
                    break;

                case 2:
                    // Pedir los datos del segundo tipo
                    System.out.print("Código: ");
                    String codigo2 = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre2 = sc.nextLine();
                    System.out.print("Detalle: ");
                    String detalle2 = sc.nextLine();
                    System.out.print("Valor (1-100): ");
                    int valor2 = sc.nextInt();
                    sc.nextLine();

                    if (!Gestion.tieneTexto(detalle2) || valor2 < 1 || valor2 > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        ClaseHija2 objeto2 = new ClaseHija2(codigo2, nombre2, detalle2, valor2);
                        if (gestion.registrar(objeto2)) {
                            System.out.println("Objeto registrado.");
                        } else {
                            System.out.println("No se ha podido registrar el objeto.");
                        }
                    }
                    break;

                case 3:
                    System.out.println(gestion.mostrar());
                    break;

                case 4:
                    System.out.print("Código: ");
                    String codigoBusqueda = sc.nextLine();
                    ClasePadre encontrado = gestion.buscar(codigoBusqueda);

                    if (encontrado != null) {
                        System.out.print(encontrado.mostrarDatos());
                    } else {
                        System.out.println("Objeto no encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Código: ");
                    String codigoOperacion = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();

                    if (gestion.realizarOperacion(codigoOperacion, cantidad)) {
                        System.out.println("Operación realizada.");
                    } else {
                        System.out.println("No se ha podido realizar la operación.");
                    }
                    break;

                case 6:
                    System.out.print("Código: ");
                    String codigoEliminar = sc.nextLine();

                    if (gestion.eliminar(codigoEliminar)) {
                        System.out.println("Objeto eliminado.");
                    } else {
                        System.out.println("Objeto no encontrado.");
                    }
                    break;

                case 7:
                    System.out.println("Hasta pronto.");
                    break;

                case 8:
                    // Pedir los datos heredados y el dato extra
                    System.out.print("Código: ");
                    String codigoNieta = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreNieta = sc.nextLine();
                    System.out.print("Detalle: ");
                    String detalleNieta = sc.nextLine();
                    System.out.print("Valor (1-100): ");
                    int valorNieta = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Dato extra: ");
                    String extra = sc.nextLine();

                    if (!Gestion.tieneTexto(detalleNieta) || !Gestion.tieneTexto(extra)
                            || valorNieta < 1 || valorNieta > 100) {
                        System.out.println("Datos incorrectos.");
                    } else {
                        ClaseNieta objetoNieta = new ClaseNieta(
                                codigoNieta, nombreNieta, detalleNieta, valorNieta, extra);

                        if (gestion.registrar(objetoNieta)) {
                            System.out.println("Objeto registrado.");
                        } else {
                            System.out.println("No se ha podido registrar el objeto.");
                        }
                    }
                    break;

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
        } while (opcion != 7);

        sc.close();
    }
}