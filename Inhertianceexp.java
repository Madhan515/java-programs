public class Inhertianceexp {
    static class father {
        void car() {
            System.out.println("He had a Thar!");
        }
    }
    static class son extends father {

    }

    public static void main(String[] args) {
        father c1 = new father();
        son s1 = new son();

        c1.car();
        s1.car();
    }
}
