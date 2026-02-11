public class Instance_class {
    static class house {
        int bhk = 2;
        String site_name = "ck Construction";
        int estimate = 2000000;
        String color = "orangeBlue";
        boolean isLocked = true;

        void lock() {
            isLocked = true;
            System.out.println("door Locked");
        }
        void unlocked() {
            isLocked = false;
            System.out.println("door unLocked");
        }

        //get class
        int getEstimate() {return estimate;}

        //get class
        void setEstimate(int estimatevalue) { estimate = estimatevalue;}
    }

    public static void main(String[] args) {
        house h1 = new house();
        house h2 = new house();

        System.out.println(h1.color);

        h2.color = "RedOrange";

        System.out.println(h2.color);

        System.out.println(h1.site_name);

        h1.unlocked();

        System.out.println(h2.estimate);

        h2.setEstimate(3000000);

        System.out.println(h2.getEstimate());

        System.out.println(h2.bhk);

        System.out.println(h2.estimate);
    }
}
