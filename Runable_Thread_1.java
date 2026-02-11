public class Runable_Thread_1 {
    static class a extends b implements Runnable {
        public void run() {
            for (int i = 0;i<5;i++) {
                System.out.println("Hey pondati!");
            }
        }
    }
    static class b implements Runnable {
        public void run() {
            for (int i = 0;i<5;i++) {
                System.out.println("solu da mama!");
            }
        }
        void display(){
            System.out.println("Trip polamaaaaa!");
        }
    }

    public static void main(String[] args) {
        a a1 = new a();
        b b1 = new b();

        Thread t1 = new Thread(a1);
        Thread t2 = new Thread(b1);

        t1.start();
        t2.start();
        b1.display();
    }
}
