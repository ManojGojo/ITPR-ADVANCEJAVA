
import java.util.Scanner;
import java.util.Arrays;

public class LinearSearch {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i; 
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] data = {5, 12, 7, 9, 21, 12, 30}; 
        System.out.println("Array: " + Arrays.toString(data));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter integer to search: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input.");
            scanner.close();
            return;
        }
        int target = scanner.nextInt();
        int index = linearSearch(data, target);
        if (index >= 0) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found in the array.");
        }
        scanner.close();
    }
}