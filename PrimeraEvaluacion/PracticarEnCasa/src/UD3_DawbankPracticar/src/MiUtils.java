import java.util.Scanner;

public class MiUtils {
    public static String leerTextoPantalla(String mensaje) {
        Scanner sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextLine();
    }
    public static boolean comprobarPatron(String patron, String texto) {
        boolean isOk = false;
        isOk = texto.matches(patron);
        return isOk;
    }
}
