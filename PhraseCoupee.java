import java.util.Scanner;

public class PhraseCoupee {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entre une phrase : ");
        String phrase = scanner.nextLine().toLowerCase();
        int lenphrase = phrase.length();
        String resultat;
        if (lenphrase > 10){
             resultat = phrase.substring(0, 10) + " ...";
        }else {
             resultat = phrase;
        }
        System.out.println("Resultat : " + resultat);
    }
}
