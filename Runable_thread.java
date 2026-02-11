public class Runable_thread {
    static class a implements Runnable {
        @Override
        public void run() {
            for (int i = 0;i<5;i++) {
                System.out.println("I love you di pondati!");
            }
        }
    }
    static class b implements Runnable {
        @Override
        public void run() {
            for (int i = 0;i<5;i++) {
                System.out.println("I love you tooo da mama!");
            }
        }
    }

    public static void main(String[] args) {
        a a1 = new a();
        b b1 = new b();

        Thread t1 = new Thread(a1);
        Thread t2 = new Thread(b1);

        t1.start();
        t2.start();
    }
}
