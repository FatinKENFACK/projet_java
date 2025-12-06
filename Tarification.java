import java.util.Scanner;

public class Tarification {
    public static  void main(String[] args){

        // EXERCICE 5 : Tarification

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Saisir le nombre d'article acheter: ");
        int nombre_article = scanner.nextInt();
        int montant_total1 = nombre_article * 150;
        int montant_total2 = nombre_article * 135;
        int montant_total3 = nombre_article * 110;
        if(nombre_article < 10){
            System.out.print("Le montant total est : " + montant_total1);
        } else if (nombre_article >= 10 && nombre_article <= 49) {
            System.out.println("Le montant total est : " + montant_total2);
        } else if (nombre_article > 49) {
            System.out.println("Le montant total est : " + montant_total3);
        }

    }
}
