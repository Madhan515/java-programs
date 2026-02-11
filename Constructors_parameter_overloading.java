public class Constructors_parameter_overloading {
    static class demo {
        String name;
        int age;

        demo() {
            name = "madhan";
            age = 18;
        }
        demo( int a) {
            name = "Damu";
            age = 20;
        }
        demo( int a, int b){
            name = "Kishore";
            age = 18;
        }
    }

    public static void main(String[] args) {
        demo d1 = new demo();

        System.out.println(d1.name);
        System.out.println(d1.age);

        demo d2 = new demo(1);

        System.out.println(d2.name);
        System.out.println(d2.age);

        demo d3 = new demo(2,3);

        System.out.println(d3.name);
        System.out.println(d3.age);

    }
}
