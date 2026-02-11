public class Encapluation {
    static class house {
        int bhk = 2;
        String site_name = "ck construction";
        int estimate = 2000000;
        String color = "orangeBlue";
        boolean isLocked = true;

        void lock() {
            isLocked = true;
            System.out.println("door locked");
        }
        void unLocked() {
            isLocked = false;
            System.out.println("door unlocked");
        }
    }

    public static void main(String[] args) {
        house h1 = new house();
        house h2 = new house();

        System.out.println(h1.color);

        h1.lock();
        h2.unLocked();
    }
}
