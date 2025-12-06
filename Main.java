public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 30, 1.65, 55);
        Person p2 = new Person("Bob", 45, 1.80, 95);

        System.out.println(p1);
        System.out.println("Est adulte ? " + p1.isAdult());

        System.out.println(p2);
        System.out.println("Est adulte ? " + p2.isAdult());
    }
}
