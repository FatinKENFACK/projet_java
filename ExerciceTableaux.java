import java.util.Arrays;

public class ExerciceTableaux {
    public static void main(String[] args) {

        int[] tabInt = new int[10];

        for (int i = 0; i < tabInt.length; i++) {
            tabInt[i] = (int)(Math.random() * 101);
        }

        System.out.println("Tableau initial : ");
        for (int i = 0; i < tabInt.length; i++) {
            System.out.print(tabInt[i] + " ");
        }
        System.out.println();

        int somme = 0;
        int produit = 1;
        int min = tabInt[0];
        int max = tabInt[0];

        for (int i = 0; i < tabInt.length; i++) {
            int val = tabInt[i];
            somme += val;
            produit *= val;
            if (val < min) min = val;
            if (val > max) max = val;
        }

        System.out.println("Somme : " + somme);
        System.out.println("Produit : " + produit);
        System.out.println("Minimum : " + min);
        System.out.println("Maximum : " + max);

        int[] tabPair = new int[10];
        int[] tabImpair = new int[10];
        int iPair = 0;
        int iImpair = 0;

        for (int i = 0; i < tabInt.length; i++) {
            if (tabInt[i] % 2 == 0) {
                tabPair[iPair++] = tabInt[i];
            } else {
                tabImpair[iImpair++] = tabInt[i];
            }
        }

        System.out.print("Éléments pairs : ");
        for (int i = 0; i < iPair; i++) {
            System.out.print(tabPair[i] + " ");
        }
        System.out.println();

        System.out.print("Éléments impairs : ");
        for (int i = 0; i < iImpair; i++) {
            System.out.print(tabImpair[i] + " ");
        }
        System.out.println();
    }
}
