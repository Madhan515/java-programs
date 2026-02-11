import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Bufferreader {
    public static void main(String[] args) {
        try{
            FileWriter fw = new FileWriter("buffer.text",true);
            BufferedWriter br = new BufferedWriter(fw);
            br.write("hey man");
            br.newLine();
            br.write("are you okey");
            br.append("what happen");
            br.close();
            System.out.println("write successfully!");
        } catch (Exception e) {
            System.out.println("something happen");
        }
    }
}
