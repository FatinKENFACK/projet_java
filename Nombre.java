public class Nombre {
    private int valeur;

    // Constructeur
    public Nombre(int valeur) {
        this.valeur = valeur;
    }

    // Getter
    public int getValeur() {
        return valeur;
    }

    // 1. Retourne le nombre de diviseurs (hors lui-même)
    public int nombreDiviseurs() {
        int count = 0;
        for (int i = 1; i <= valeur / 2; i++) {
            if (valeur % i == 0) {
                count++;
            }
        }
        return count;
    }

    // 2. Vérifie si le nombre est premier
    public boolean estPremier() {
        if (valeur <= 1) return false;
        for (int i = 2; i <= Math.sqrt(valeur); i++) {
            if (valeur % i == 0) return false;
        }
        return true;
    }

    // 3. Vérifie si le nombre est parfait
    public boolean estParfait() {
        // Tableau des 5 premiers nombres parfaits connus
        int[] parfaits = {6, 28, 496, 8128, 33550336};
        for (int p : parfaits) {
            if (valeur == p) return true;
        }
        return false;
    }

    // 4. Vérifie si deux nombres sont amis
    // Deux nombres sont amis si la somme des diviseurs propres de l’un = l’autre
    public boolean estAmi(Nombre nb) {
        return sommeDiviseurs(valeur) == nb.getValeur() &&
                sommeDiviseurs(nb.getValeur()) == valeur;
    }

    // Méthode auxiliaire : somme des diviseurs propres
    private int sommeDiviseurs(int n) {
        int somme = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                somme += i;
            }
        }
        return somme;
    }

    @Override
    public String toString() {
        return "Nombre : " + valeur;
    }
}
