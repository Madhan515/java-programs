public class rotation_of_another {
    public static void main(String[] args) {
        String s1 = "abcd";//modify it to accept user input
        String s2 = "cdab";//modify it to accept user input

        if (s1.length() == s2.length() && (s1 + s1).contains(s2)) {
            System.out.println("Rotation");
        }
        else {
            System.out.println("Not Rotation");
        }
    }
}
