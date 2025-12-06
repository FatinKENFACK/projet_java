import java.util.Scanner;

public class Produit_Nombre {
    public static void main(String[] agrs){

        // EXERCICE 4 : Signe du produit de deux nombre

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Entre le 1er nombre : ");
        double nombre1 = scanner.nextDouble();
        System.out.print("Entrer le 2nd nombre : ");
        double nombre2 = scanner.nextDouble();
        if(nombre1 < 0 || nombre2 < 0){
            System.out.println("Produit negatif");
        }else{
            System.out.println("Produit positif");
        }
    }
}
