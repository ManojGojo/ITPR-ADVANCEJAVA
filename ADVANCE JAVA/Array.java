import java.util.*;
public class Array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = scanner.nextInt();
        int sum=0;
        int[] arr = new int[size];
        System.out.println("Enter elements of array: ");
        for(int i=0; i<size; i++) {
            arr[i] = scanner.nextInt();
            sum=sum+arr[i];

        }
        System.out.println("Sum of array elements: " + sum);
        scanner.close();
    }

    
}
