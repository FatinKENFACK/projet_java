import java.util.Scanner;
public class Verbe {
    public static void main(String[] agrs){
        // Exercice 10: Groupe du verbe

    Scanner scanner = new Scanner(System.in);
    System.out.println("Entrer un verbe de votre choix : ");
    String verbe = scanner.nextLine().toLowerCase();
    if (verbe.endsWith("er")){
        System.out.println(verbe + " est un verbe du premier groupe");
    } else if (verbe.endsWith("ir")) {
        System.out.println( verbe +" est un verbe de deuxieme groupe");
    } else if (verbe.endsWith("oire") || verbe.endsWith("oir")) {
        System.out.println(verbe + " est un verbe du troisieme groupr");
    }else {
        System.out.println("Desolé votre mot n'est pas reconnu comme étant un verbe");
    }
    scanner.close();
    }
}
