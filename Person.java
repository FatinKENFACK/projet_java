public class Person {
    // Attributs
    private String nom;
    private int age;
    private double taille; // en mètres
    private double poids;  // en kg

    // Constructeur
    public Person(String nom, int age, double taille, double poids) {
        this.nom = nom;
        this.age = age;
        this.taille = taille;
        this.poids = poids;
    }

    // Méthode pour calculer l'IMC
    public double calculIMC() {
        return poids / (taille * taille);
    }

    // Méthode pour donner la signification de l'IMC
    public String significationIMC() {
        double imc = calculIMC();

        if (imc < 18.5) {
            return "Maigreur : Poids inférieur à la normale";
        } else if (imc >= 18.5 && imc <= 24.9) {
            return "Normal : Poids normal";
        } else if (imc >= 25.0 && imc <= 29.9) {
            return "Surpoids : Surpoids";
        } else if (imc >= 30.0 && imc <= 34.9) {
            return "Obésité niveau 1 : Obésité modérée";
        } else {
            return "Obésité sévère ou autre classification";
        }
    }

    // Vérifie si la personne est adulte (>18 ans)
    public boolean isAdult() {
        return age > 18;
    }

    // Description textuelle de l'objet
    @Override
    public String toString() {
        return "Nom : " + nom +
                ", Âge : " + age +
                ", Taille : " + taille + " m" +
                ", Poids : " + poids + " kg" +
                ", IMC : " + String.format("%.2f", calculIMC()) +
                " (" + significationIMC() + ")";
    }
}
