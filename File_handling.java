import java.io.FileWriter;
import java.util.Scanner;

public class File_handling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            FileWriter fw = new FileWriter("maaa1.txt");
            fw.write("madhan");
            fw.append("thulasi");
            fw.write("\n");
            String a;
            fw.write(sc.nextLine());
            fw.close();
            System.out.println("enjoy your life");
        } catch (Exception e) {
            System.out.println("something happen");
        }
    }
}