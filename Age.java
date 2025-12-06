import java.util.Scanner;

public class Age {
    public static void main(String[] args){
        // EXERCIE 2 : Reduction en fonction de l'age

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrer votre age : ");
        int age = scanner.nextInt();
        if(age < 26){
            System.out.println("Vous etes au tarif reduit");
        }else {
            System.out.println("Desole vous n'etes pas eligible au tarif");
        }
    }
}
