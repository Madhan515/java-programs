import java.util.Scanner;
public class Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name:");
        String name = sc.nextLine();
        System.out.println("Enter a age:");
        int age = sc.nextInt();
        System.out.println("Enter a Address:");
        String Address = sc.nextLine();
        System.out.println("Enter a rollNumber:");
        int rollNumber = sc.nextInt();
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("Address:"+Address);
        System.out.println("rollNumber:"+rollNumber);
    }
}
