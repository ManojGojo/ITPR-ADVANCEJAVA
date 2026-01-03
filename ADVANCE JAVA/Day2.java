import java.util.Scanner;
public class Day2 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
         System.out.println("Enter num1: ");
            int num1 = scanner.nextInt();
            System.out.println("Enter num2: ");
            int num2 = scanner.nextInt();
    
            try{
            System.out.println(num1/num2);
            
            }
               catch(Exception e){
            System.out.println("You cannot divide a number by zero");
        }
     System.out.println("End of the program");
}
}
