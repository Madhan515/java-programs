public class Palindrome_check {
    public static void main(String[] args) {
        String str = "madam";//modify it to accept user input
        String rev = "";
        for (int i = str.length()-1;i>=0;i--) {
            rev += str.charAt(i);
        }
        if (str.equals(rev)) {
            System.out.println(str + "is a palindrome");
        }
        else {
            System.out.println(str + "is not a palindrome");
        }
    }
}
