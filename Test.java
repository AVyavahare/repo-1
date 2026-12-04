import utility.*;

public class Test {
    public static void main(String[] args) {
        Person p1 = new Person();
        Person p2 = new Person("Anamika", 9, 9, 2026);

        System.out.println(p1.displayPerson());
        System.out.println(p2.displayPerson());
    }
}
