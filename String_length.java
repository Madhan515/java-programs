public class String_length {
    public static void main(String[] args) {
        String str = "hello";//modify it to accept usre input
        int length = 0;
        for (char c : str.toCharArray()) {
            length++;
        }
        System.out.println("Length:"+length);
    }
}
