import java.util.Scanner;
public class Incomes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat();
        if (a<=7000.89) {
            System.out.println("Schoolarship not Eligible!");
        }
        else {
            System.out.println("Schoolarship Eligible!");
        }
    }
}
