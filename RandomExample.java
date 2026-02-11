import java.util.Random;
public class RandomExample {
    public static void main(String[] args) {
        Random rand = new Random();
        int newnum = 0;

        // Loop until we randomly get 5
        while (newnum != 5) {
            newnum = rand.nextInt(11); // generates 0 to 10
            System.out.println(newnum);
        }
    }
}