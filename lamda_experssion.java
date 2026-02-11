public class lamda_experssion {

    interface a {
        void display();
        void dis();
    }
    public static void main(String[] args) {
        a a1 = new a() {
            @Override
            public void display() {
                System.out.println("hey kishore");
            }

            @Override
            public void dis() {
                System.out.println("chapu damu");
            }
        };
        a1.display();
        a1.dis();
    }
}
