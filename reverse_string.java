public class reverse_string {
    public static void main(String[] args) {
        String str = "hello";//modify it to accept user input
        String rev = "";
        for (int i = str.length()-1;i>=0;i--) {
            rev += str.charAt(i);
        }
        System.out.println("Reversed String:"+rev);
    }
}
