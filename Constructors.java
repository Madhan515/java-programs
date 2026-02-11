public class Constructors {
    static class display {
        String name;
        int age;

        display() {
            name = "madhan";
            age = 18;
        }
    }

    public static void main(String[] args) {
        display d1 = new display();

        System.out.println(d1.name);
        System.out.println(d1.age);
    }
}
