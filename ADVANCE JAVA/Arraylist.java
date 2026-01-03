import java.util.ArrayList;
public class Arraylist {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("Fruits in the list:");
        for (String fruit : list) {
            System.out.println(fruit);
        }
        list.set(0, "Mango");
        System.out.println("After updating, first fruit: " + list.get(0));
         System.out.println(list.get(1));
    }
}