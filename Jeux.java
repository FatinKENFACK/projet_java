import java.util.Scanner;

public class Jeux {
    public static void main(String[] args){


        // EXERCICE 9 : JEU

        Scanner scanner = new Scanner(System.in);

        int nbAleatoire = (int)(Math.random() * 10) + 1;
        int nombreTentative = 0;
        int proposition = 0;

        while ( proposition != nbAleatoire){
            System.out.print("Votre proposition: ");
            proposition = scanner.nextInt();

            nombreTentative ++;

            if(proposition > nbAleatoire){
                System.out.println("C'est plus grand");
            } else if (proposition < nbAleatoire) {
                System.out.println("C'est plus petit");
            }else{
                System.out.println("Bravo vous avez trouve le nombre " + nbAleatoire);
                System.out.println("Le nombre de tentative est : " + nombreTentative);
            }

        }


    }
}
