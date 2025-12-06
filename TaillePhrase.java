import java.util.Scanner;
public class TaillePhrase {
    public static void main(String[] args){

        // EXERCICE2 : TAILLE D'UNE PHRASE

        Scanner scanner = new Scanner(System.in);
        System.out.println("Veiller saisir une phrase: ");
        String phrase = scanner.nextLine();
        int longueur = phrase.length();
        if (longueur < 20){
            System.out.println("La phrase est courte");
        } else if (longueur >= 20 && longueur < 50) {
            System.out.println("La phrase a une longueur moyenne");
        }else {
            System.out.println("La phrase est longue");
        }
        scanner.close();
    }
}
