import java.util.Scanner;
public class SaisiMot {
    public static void main(String[] agrs){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Saissez un mot : ");
        String mot = scanner.nextLine().toLowerCase();
        char premiere = mot.charAt(0);
        char derniere = mot.charAt(mot.length() - 1);
        int nblettre = mot.length();
        System.out.println("Première lettre : " + premiere);
        System.out.println("Dernière lettre : " + derniere);
        System.out.println("Nombre de lettres : " + nblettre);

        scanner.close();
    }
}
