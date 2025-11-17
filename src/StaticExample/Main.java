package StaticExample;

public class Main {
    public static void main(String[] args) {
        Human sanjeevi = new Human(12, "Sanjeevi");
        Human sanjeevi2 = new Human(15, "Sanjeevi2");

        System.out.printf("%d\n", Human.population);
        System.out.printf("%d", Human.population);
    }
}
