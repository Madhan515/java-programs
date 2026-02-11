import java.sql.SQLOutput;
import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int num;
        do {
            num = sc.nextInt();
            sum = sum+num;
        }while (num>0);
        System.out.println(sum);
    }
}
