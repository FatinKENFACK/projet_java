import java.util.Scanner;

public class Compteur_ameliorer {
    public static void main(String[] args){

        //EXERCICE 6s : Suite et fin

        Scanner scanner = new Scanner(System.in);
        System.out.print("Veuiller saisir un nombre afin que nous comptons jusqu'a ce dernier: ");
        int nombre = scanner.nextInt();
        for(int i = 0; i <= nombre; i++){
            System.out.println(i);
        }

    }
}
