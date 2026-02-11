import java.util.Scanner;

public class Prime_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        boolean a = true;
        if (n<=1) {
            a = false;
        }
        else {
            for (int i=2;i<=n;i++) {
                if (n%2==0) {
                    a = false;
                    break;
                }
            }
        }
        if (a) {
            System.out.println("Prime number:"+n);
        }
        else {
            System.out.println("Not prime number:"+n);
        }
    }
}
