public class Method_overloading {
    public static void display(int a, int b) {
        System.out.println("Integer:"+(a+b));
    }

    public static void display(String s) {
        System.out.println("String:"+s);
    }

    public static void main(String[] args) {
        display(2,3);
        display("Madhan");
    }
}
