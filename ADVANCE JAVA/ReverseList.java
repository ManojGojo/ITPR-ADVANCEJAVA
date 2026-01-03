/*REVERSE A LIST WITHOUT USING INBUILT FUNCTION
import java.util.ArrayList;
import java.util.List;

public class ReverseList {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");
        fruits.add("date");
        fruits.add("elderberry");

        System.out.println("Original: " + fruits);

            for (int i = 0; i < fruits.size() / 2; i++) {
            String temp = fruits.get(i);
            fruits.set(i, fruits.get(fruits.size() - 1 - i));
            fruits.set(fruits.size() - 1 - i, temp);
        }
        System.out.println("Reversed (swap): " + fruits);

        
        List<String> reversed = new ArrayList<>();
        for (int i = fruits.size() - 1; i >= 0; i--) {
            reversed.add(fruits.get(i));
        }
        System.out.println("Reversed (new list): " + reversed);

        
        List<String> streamReversed = new ArrayList<>();
        fruits.forEach(item -> streamReversed.add(0, item));
        System.out.println("Reversed (add at index 0): " + streamReversed);
    }
}

*/


/*  EvenSum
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
}*/