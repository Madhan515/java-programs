public class start_end_same_character {
    public static void main(String[] args) {
        String str = "level";//modify it to accept user input

        if (str.charAt(0) == str.charAt(str.length()-1)) {
            System.out.println("Starts and ends with same character");
        }
        else {
            System.out.println("Different start and end");
        }
    }
}
