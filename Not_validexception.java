import java.util.Scanner;

public class Not_validexception {
    static class NotvalidException extends Exception{
        public NotvalidException(String s) {
            super(s);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try{
            int age = sc.nextInt();
            if (age<15) {
                throw  new NotvalidException("Your not eligible");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
