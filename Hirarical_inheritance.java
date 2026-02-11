public class Hirarical_inheritance {
    static class dog {
        void bark() {
            System.out.println("barks");
        }
    }
    static class house extends dog{
        void run(){
            System.out.println("running");
        }
    }
    static class cat extends dog {
        void meow() {
            System.out.println("meow");
        }
    }
    static class animal extends dog {
        void lion () {
            System.out.println("Eating");
        }
    }
    public static void main(String[] args) {
        cat c1 = new cat();
        dog d1 = new dog();
        animal a1 = new animal();
        house h1 = new house();

        c1.meow();
        a1.lion();
        d1.bark();
        h1.bark();
        a1.bark();
        c1.bark();
    }
}
