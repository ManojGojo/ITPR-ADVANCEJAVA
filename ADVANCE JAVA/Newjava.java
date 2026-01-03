import java.util.Scanner;
public class Newjava {
     int rollNo;
    String name;

    public Newjava(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

  
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Name: ");
        String nameInput = scanner.nextLine();
        System.out.println("Enter Roll No: ");
        int rollNoInput = scanner.nextInt();
        System.out.println("Roll No: " + rollNoInput + ", Name: " + nameInput);
        scanner.close();
       
    }

    
}
