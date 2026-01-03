import java.util.Scanner;
public class Num2 {
    int rollNo;
    String name;

     public Num2(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
}

 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Name: ");
        String nameInput = scanner.nextLine();
        System.out.println("Enter Roll No: ");
        int rollNoInput = scanner.nextInt();
        scanner.nextLine(); 
        System.out.println("Enter the sallary :");
        int salary = scanner.nextInt();
        System.out.println("Roll No: " + rollNoInput + ", Name: " + nameInput + ", Salary: " + salary);
        scanner.close();
 }
}