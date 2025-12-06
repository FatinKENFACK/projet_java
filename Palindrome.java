import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer votre nom: ");
        String mot = scanner.nextLine().toLowerCase();
        String inverse = new StringBuilder(mot).reverse().toString();
        if(mot.equals(inverse)){
            System.out.println(mot + " est bien un palindrome");
        }else {
            System.out.println("Desole ce mot n'est pas un palindrome");
        }
        scanner.close();
    }
}
