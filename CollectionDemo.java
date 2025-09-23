import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        Collections.sort(list);
        System.out.println("Fruits in the list: " + list);
        System.out.println(list.get(1));
        list.remove("Banana");
        System.out.println("After removing Banana: " + list);
        list.set(1,"Grapes");
        System.out.println("list: " + list);
        System.out.println(list.contains("Apple"));
        System.out.println(list.isEmpty());
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(100);
        numbers.add(20);
        numbers.add(130);
        Collections.sort(numbers);
        System.out.println("Numbers in the list:" + numbers);
        System.out.println(numbers.get(2));
        System.out.println(Collections.binarySearch(numbers, 20));
        Iterator<String>

    }
}
