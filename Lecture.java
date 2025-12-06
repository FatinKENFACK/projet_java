import java.util.Scanner;

public class Lecture {
    public static void main(String[] args){

        // EXERCIECE 1 : Calcule

        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer votre 1er entier : ");
        int entier1 = scanner.nextInt();
        System.out.print(" Entrer votre 2nd entier : ");
        int entier2 = scanner.nextInt();

        System.out.println("Vos entiers sont : " + entier1 + " et " + entier2);
        int somme = entier1 + entier2;
        System.out.println("La somme est : " + somme);
        int diffence = entier1 - entier2;
        System.out.println("La difference est : " + diffence);
        int produit = entier1 * entier2;
        System.out.println("Le produiit est : " + produit);
        int quotient = entier1 / entier2;
        System.out.println("Le quotient est : " + quotient);
    }
}
