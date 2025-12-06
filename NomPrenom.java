import java.util.Locale;
import java.util.Scanner;

public class NomPrenom {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Entrer votre nom : ");
        String nom = scanner.nextLine().toUpperCase(Locale.ROOT);
        System.out.println("Entrer votre prenom: ");
        String prenom = scanner.nextLine().toLowerCase() ;
        int longueur_nom = nom.length();
        int longueur_prenom = prenom.length();
        String prenomformat = prenom.substring(0, 1).toUpperCase() + prenom.substring(1);
        System.out.println("Votre nom est: "+ nom + " et contient " + longueur_nom + " caracteres");
        System.out.println("Votre prenom est " + prenom + " et contient " + longueur_prenom + " caracteres");

        scanner.close();
    }
}
