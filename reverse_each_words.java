public class reverse_each_words {
    public static void main(String[] args) {
        String str = "java is fun";//modify it to accept user input
        String[] words = str.split(" ");

        for (String word : words) {
            String rev = "";
            for (int i = word.length()-1;i>=0;i--) {
                rev += word.charAt(i);
            }
            System.out.println(rev + " ");
        }
    }
}
