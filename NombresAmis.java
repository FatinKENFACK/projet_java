import java.util.Scanner;

public class NombresAmis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Saisie des nombres
        System.out.print("Entrez le premier nombre : ");
        int n1 = sc.nextInt();

        System.out.print("Entrez le deuxième nombre : ");
        int n2 = sc.nextInt();

        // Calcul de la somme des chiffres
        int somme1 = sommeChiffres(n1);
        int somme2 = sommeChiffres(n2);

        // Affichage des résultats
        System.out.println("Somme des chiffres de " + n1 + " = " + somme1);
        System.out.println("Somme des chiffres de " + n2 + " = " + somme2);

        // Vérification
        if (somme1 == somme2) {
            System.out.println("Ces deux nombres sont amis.");
        } else {
            System.out.println("Ces deux nombres ne sont pas amis.");
        }

        sc.close();
    }

    // Méthode pour calculer la somme des chiffres d'un entier
    public static int sommeChiffres(int nombre) {
        int somme = 0;
        nombre = Math.abs(nombre); // au cas où l'utilisateur saisit un nombre négatif

        while (nombre > 0) {
            int chiffre = nombre % 10; // extrait le dernier chiffre
            somme += chiffre;          // l'ajoute à la somme
            nombre /= 10;              // supprime le dernier chiffre
        }
        return somme;
    }
}
