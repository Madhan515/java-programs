import java.util.Scanner;

public class Multiple_table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int sum = sc.nextInt();
        for (int i=1;i<=10;i++) {
            System.out.println(sum+"x"+i+"="+(sum*i));
        }

    }
}
