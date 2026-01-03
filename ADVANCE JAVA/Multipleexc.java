import java.util.Scanner;

public class Multipleexc { public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
         System.out.println("Enter num1: ");
            int num1 = scanner.nextInt();
            System.out.println("Enter num2: ");
            int num2 = scanner.nextInt();
    
            try{
            System.out.println(num1/num2);
            System.out.println("End of the program");
            
            }
               catch(ArithmeticException e){
            System.out.println("Exception: " + e.getMessage());
        }
                catch(NullPointerException ae){
            System.out.println("You cannot divide a number by zero");
                }
                catch(Exception ex){
            ex.printStackTrace();
        }
    
}
}
