import java.util.Scanner;

public class Multiple {
    public static void main(String[] args){

        // EXERCICE 8

        Scanner scanner = new Scanner(System.in);

        System.out.println("Les multiples de 5 sont : ");
        for (int i = 5; i <= 50; i += 5){
            System.out.println(i);
        }

        System.out.println("Entrer un nombre afin d'afficher ses multiple : ");
        int nombre1 = scanner.nextInt();
        System.out.println("Entrer un autre de fin d'afficage : ");
        int nombre2 = scanner.nextInt();
        System.out.println("Les multiples de " + nombre1 + " jusqu'a " + nombre2 + " sont : ");

        for(int i = nombre1; i <= nombre2; i += nombre1){
            System.out.println(i);
        }

    }
}
