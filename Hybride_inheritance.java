public class Hybride_inheritance {
    static class vivo{
        void vivo1() {
            System.out.println("Snapdrogan");
        }
    }
    static class vivot2 extends vivo {
        void vivo2() {
            System.out.println("20000");
        }
    }
    static class vivox200 extends vivo {
        void vivo3() {
            System.out.println("120000");
        }
    }
    static class vivot2x extends vivot2 {
        void ram() {
            System.out.println("12Gb");
        }
    }
    static class vivot2pro extends vivot2 {
        void rom() {
            System.out.println("256Gb");
        }
    }
    static class vivox200pro extends vivox200 {
        void ram() {
            System.out.println("12Gb");
        }
    }
    static class vivox200ultrapro extends vivox200 {
        void rom() {
            System.out.println("256Gb");
        }
    }
    public static void main(String[] args) {
        vivo s1 = new vivo();
        vivot2 s2 = new vivot2();
        vivox200 s3 = new vivox200();
        vivot2x s4 = new vivot2x();
        vivot2pro s5 = new vivot2pro();
        vivox200pro s6 = new vivox200pro();
        vivox200ultrapro s7 = new vivox200ultrapro();

        s1.vivo1();
        s2.vivo2();
        s3.vivo3();
        s4.ram();
        s5.rom();
        s6.ram();
        s7.rom();

        s3.vivo3();
        s7.vivo1();

    }
}
