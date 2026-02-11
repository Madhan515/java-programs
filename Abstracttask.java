public class Abstracttask {
    abstract static class zoo {
        abstract void wildanimal();
        abstract void food();
    }
    static class lion extends zoo {
        void wildanimal() {
            System.out.println("Eating");
        }
        void food() {
            System.out.println("animal foods");
        }
    }
    static class tiger extends zoo {
        void wildanimal() {
            System.out.println("Sleep");
        }
        void food() {
            System.out.println("fruits");
        }
    }

    public static void main(String[] args) {
        lion l = new lion();
        tiger t = new tiger();

        l.wildanimal();
        l.food();

        t.wildanimal();
        t.food();
    }
}
