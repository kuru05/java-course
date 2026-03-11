import java.util.Scanner;

public class Multiply {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Quel est le nombre dont vous voulez voir la table ? ");
            int nombre = scanner.nextInt();
            for (int i = 1; i <= 10; i++) {
                System.out.println(nombre + " x " + i + " = " + (nombre * i));
            }

            System.out.println("--- Table terminée ---");
        }
    }
}