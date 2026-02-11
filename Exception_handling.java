import java.util.Scanner;

public class Exception_handling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int a = 10/0;
            System.out.println(a);
        } catch (Exception e) {
            System.out.println(e);
        }
        try {

            int b = sc.nextInt();
            System.out.println(b);
        }catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("madhan");
    }

}
