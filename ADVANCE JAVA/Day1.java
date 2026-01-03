public class Day1 {
    int rollNo;
    String name;

    public Day1(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter Name: ");
        String nameInput = scanner.nextLine();
        System.out.print("Enter Roll No: ");
        String rollNoInput = scanner.nextLine();
        System.out.printf("Roll No: %s, Name: %s%n", rollNoInput, nameInput);
        scanner.close();
        
    }
}