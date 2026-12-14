import java.util.Scanner;

void main() {
    IO.println("Dawbank");
    Scanner scan = new Scanner(System.in);

    final String ibanPattern = "[A-Z]{2}[0-9]{22}";
    final String titularPattern = "[a-z A-Z]{3,}";

    IO.println("Nombre del titular: ");
    String titular = scan.nextLine();
    IO.println("Numero de IBAN: ");
    String iban = scan.nextLine();



}
