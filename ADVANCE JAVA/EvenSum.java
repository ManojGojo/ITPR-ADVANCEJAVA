// Save as EvenSum.java
import java.util.ArrayList;

public class EvenSum {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);
        numbers.add(25);
        numbers.add(30);
        numbers.add(7);
        numbers.add(42);

        int sum = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                sum += num;
            }
        }

        System.out.println("ArrayList: " + numbers);
        System.out.println("Sum of even numbers: " + sum);
    }
}