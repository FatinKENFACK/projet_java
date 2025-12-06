import java.util.Scanner;

public class Bonjour_java {
    public static void main(String[] agrs){

        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer votre nom : ");

        String nom = scanner.nextLine();

        System.out.println("Bonjour " + nom);

    }
}
