// import java.util.Iterator;
// import java.util.LinkedList;

// public class Collectionspractice {
//     public static void main(String[] args) {
//         LinkedList<Integer> list = new LinkedList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);
//         list.add(1, 15);
//         Iterator<Integer> it = list.iterator();
//         for(int num: list){
//             System.out.println(num);
//         }   
//     }
// }

// import java.util.HashSet;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         HashSet<Integer> set = new HashSet<>();
//         set.add(1);
//         set.add(2);
//         set.add(3);
//         set.add(2); // Duplicate, will not be added
//         set.add(4);
//         System.out.println(set); // Output may be in any order
//     }
// }

// import java.util.HashMap;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         HashMap<Integer, String> map = new HashMap<>();
//         map.put(101, "Alice");
//         map.put(102, "Bob");
//         map.put(103, "Charlie");
//         System.out.println(map);
//         System.out.println("value of the key 102: " + map.get(102));
//         System.out.println("KEy 104 is "+map.containsKey(104));
        
//     }
// }

// import java.util.ArrayList;
// import java.util.Collections;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<>();
//         list.add("Orange");
//         list.add("Grape");
//         list.add("Apple");
//         System.out.println(list);
//         Collections.sort(list);
//         System.out.println(list);
//     }
// }

// import java.util.HashMap;
// import java.util.Iterator;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         HashMap<String, Integer> map = new HashMap<>();
//         map.put("Math", 90);
//         map.put("Science", 85);
//         map.put("English", 88);
//         System.out.println("Original Map: " + map);
//         Iterator<String> it = map.keySet().iterator();
//         while(it.hasNext()){
//             String key = it.next();
//             Integer value = map.get(key);
//             System.out.println(key + ": " + value);
//     }
// }
// }

// import java.util.TreeSet;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         TreeSet<Integer> set = new TreeSet<>();
//         set.add(5);
//         set.add(2);
//         set.add(8);
//         set.add(1);
//         set.add(5);
//         set.add(3);
//         System.out.println("Sorted Set: " + set);
//     }
// }

// import java.util.ArrayList;
// import java.util.Collections;

// public class Collectionspractice{
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);   
//         list.add (30);
//         list.add(40);
//         list.add(50);
//         System.out.println("Original List: " + list);
//         System.out.println(Collections.binarySearch(list, 30));
//         System.out.println(Collections.binarySearch(list, 25));  
//       }
// }

// import java.util.LinkedList;
// import java.util.Queue;

// public class Collectionspractice{
//     public static void main(String[] args) {
//        Queue<String>number = new LinkedList<>();
//        number.offer("TASK 1");
//          number.offer("TASK 2");
//          number.offer("TASK 3");
//          number.offer("TASK 4");
//          while (!number.isEmpty()) {
//             System.out.println("My " + number.poll());
//          }
//     }
// }

import java.util.PriorityQueue;

public class Collectionspractice{
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);
        pq.add(2);     
        pq.add (8);
        pq.add(1);
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
    }
}