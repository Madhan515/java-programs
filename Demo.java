import java.util.Scanner;
public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Name:");
        System.out.println("Enter a Age:");
        String name = sc.nextLine();
        int age = sc.nextInt();
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}
