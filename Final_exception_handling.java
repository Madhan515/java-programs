import java.util.Scanner;

public class Final_exception_handling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aa = 0;

        try {
            int a = sc.nextInt();
            System.out.println(a);
        }catch (Exception e) {
            aa = 1;
            System.out.println(e);
        }
        finally {
            if (aa==1) {
                System.out.println("found the error!");
            }
            else {
                System.out.println("error not found!");
            }
        }
    }
}
