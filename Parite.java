import java.util.Scanner;

public class Parite {
    public static void main(String[] args){

        // EXERCICE 7 PARITE D'UN NOMBRE

        Scanner scanner = new Scanner(System.in);
        System.out.println("Veuiller entrer un chiffre : ");
        int chiffre = scanner.nextInt();

        if(chiffre % 2 == 0){
            System.out.println("Le chiffre " + chiffre + " est pair");
        }else {
            System.out.println("Le chiffre " + chiffre + " est inpair");
        }
        int nouveau1 = chiffre +2;

        System.out.println("Les 10 autres chiffres de meme nature sont: ");
        for(int i = chiffre + 2; i <= chiffre + 20; i = i + 2){

            System.out.println(i);
        }


    }
}
