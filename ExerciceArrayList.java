import java.util.ArrayList;

public class ExerciceArrayList {
    public static void main(String[] args) {
        // Initialisation des ArrayList
        ArrayList<String> pays = new ArrayList<>();
        pays.add("France");
        pays.add("Allemagne");
        pays.add("Russie");
        pays.add("USA");
        pays.add("Chine");

        ArrayList<Integer> population = new ArrayList<>();
        population.add(62);
        population.add(82);
        population.add(288);
        population.add(200);
        population.add(1290);

        int min = population.get(0);
        int indexMin = 0;

        for (int i = 1; i < population.size(); i++) {
            if (population.get(i) < min) {
                min = population.get(i);
                indexMin = i;
            }
        }

        System.out.println("Pays avec la plus faible population : "
                + pays.get(indexMin) + " (" + min + " millions)");

        System.out.println("Pays avec une population > 200 millions :");
        for (int i = 0; i < population.size(); i++) {
            if (population.get(i) > 200) {
                System.out.println(pays.get(i) + " (" + population.get(i) + " millions)");
            }
        }


    }

}
