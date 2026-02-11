public class Abstract_class {
    abstract static class nexon {
        abstract void wheels();
        abstract void as_control();
    }
    static class nexonbase extends nexon {
        @Override
        void as_control() {
            System.out.println("manual ac control");
        }
        @Override
        void wheels() {
            System.out.println("steel wheel");
        }
    }
    static class nexontop extends nexonbase {
        void ac_control() {
            System.out.println("automatic ac control");
        }
        @Override
        void wheels() {
            System.out.println("allow wheels");
        }
    }
    public static void main(String[] args) {
        nexonbase b1 = new nexonbase();
        nexontop t1 = new nexontop();

        b1.as_control();
        b1.wheels();

        t1.ac_control();
        t1.wheels();
    }
}

