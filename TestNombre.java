public class TestNombre {
    public static void main(String[] args) {
        Nombre n1 = new Nombre(16);
        Nombre n2 = new Nombre(17);
        Nombre n3 = new Nombre(28);
        Nombre n4 = new Nombre(220);
        Nombre n5 = new Nombre(284);

        // Test nombreDiviseurs
        System.out.println(n1 + " a " + n1.nombreDiviseurs() + " diviseurs propres.");

        // Test estPremier
        System.out.println(n2 + " est premier ? " + n2.estPremier());

        // Test estParfait
        System.out.println(n3 + " est parfait ? " + n3.estParfait());

        // Test estAmi
        System.out.println(n4 + " et " + n5 + " sont amis ? " + n4.estAmi(n5));
    }
}
