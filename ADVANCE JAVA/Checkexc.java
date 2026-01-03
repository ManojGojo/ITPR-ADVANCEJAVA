import java.io.FileReader;
import java.util.*;
public class Checkexc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      ;
        try {
            FileReader file = new FileReader("abc.txt");
            System.out.println("File opened successfully");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
    
}
