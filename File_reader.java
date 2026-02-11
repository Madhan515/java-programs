import java.io.FileReader;
import java.io.IOException;

public class File_reader {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("sample.txt");
            int i;
            while ((i = fr.read()) != -1) {   // read character by character
                System.out.print((char) i);
            }
            fr.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}