import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Rettangolo rettangolo = new Rettangolo(inputLato(scanner,"Inserisci il valore della base: "), inputLato(scanner,"Inserisci il valore dell'altezza: "), tipoForma.Rettangolo);
        rettangolo.calcolaArea();

        Triangolo triangolo = new Triangolo(inputLato(scanner,"Inerisci il valore della base: "),inputLato(scanner,"Inserisci il valore dell'altezza: "), tipoForma.Triangolo);
        triangolo.calcolaArea();

    }

    public static double inputLato(Scanner scanner, String message){
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Inserisci un valore valido");
                scanner.next();
            }
        }
    }
}