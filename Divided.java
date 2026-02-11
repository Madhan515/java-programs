import java.util.Scanner;
public class Divided {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = sc.nextInt();
        if ((sum%3==0)&&(sum%5==0)) {
            System.out.println("Divided by 3 and 5");
        }
        else {
            System.out.println(" not Divided by 3 and 5");
        }
    }
}
