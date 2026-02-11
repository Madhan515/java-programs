import java.util.Scanner;
public class If {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a==10) {
            System.out.println("Thulasi");
        }
        else if(a<=20) {
            System.out.println("Madhan Thulasi");
        }
        else {
            System.out.println("Yuvasree Chiru");
        }
    }
}

