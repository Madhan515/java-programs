import java.util.Scanner;

public class addition_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");//Enter two numbers separated by comma
        String input = sc.nextLine();
        sc.close();
        String[] parts = input.split(",");//Split by comma
        int num1 = Integer.parseInt(parts[0].trim());
        int num2 = Integer.parseInt(parts[1].trim());
        int res = num1+num2;
        System.out.println("First Number:"+num1);
        System.out.println("Second Number:"+num2);
        System.out.println(num1+"+"+num2+"="+res);
    }
}
