public class Interface {
    interface a {
        void sound();
    }

    interface b {
        void sound();
    }

    interface c {
        void sound();
    }

    interface d {
        void sound();
    }

    static class e implements a, b, c, d {
        public void sound() {
            System.out.println("meow");
            System.out.println("madhan");
            System.out.println("Damu");
            System.out.println("kishore");
        }
    }

    public static void main(String[] args) {
        e c1 = new e();

        c1.sound();
    }

}
