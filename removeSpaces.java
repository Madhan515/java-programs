import java.util.Scanner;

public class removeSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String temp = sc.nextLine();
        String del_string = str.replaceAll(temp,"");
        System.out.println("String without"+temp+":"+ del_string);
    }
}
