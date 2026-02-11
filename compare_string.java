public class compare_string {
    public static void main(String[] args) {
        String s1 = "hello";//modify it to accept user input
        String s2 = "hello";//modify it to accept user input
        boolean equal = true;

        if (s1.length()!= s2.length()) {
            equal = false;
        }
        else {
            for (int i = 0;i< s1.length();i++) {
                if (s1.charAt(i) != s2.charAt(i)) {
                    equal = false;
                    break;
                }
            }
        }
        System.out.println("Equal?" + equal);
    }
}
