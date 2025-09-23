// import java.util.PriorityQueue;

// public class CollectionDemo2 {
//     public static void main(String[] args) {
//         PriorityQueue<Integer> pq = new PriorityQueue<>();
//         pq.add(10);
//         pq.add(20);     
//         pq.add (5);
//         pq.add(15);
//         System.out.println(pq);
//         pq.poll();
//         System.out.println(pq);
//     }
// }

// import java.util.ArrayDeque;
// import java.util.Deque;

// public class CollectionDemo2{
//     public static void main(String[] args) {
//         Deque<Integer> number = new ArrayDeque<>();
//         number.addFirst(10);
//         number.addLast(20);
//         number.add(5);
//         number.add(15);
//         System.out.println(number);
//         number.removeFirst();
//         number.removeLast();
//         System.out.println(number);
//     }
// }
// interface A {
//     void sum(); 
// }
// class B implements A{
//     public void sum() {
//         System.out.println(12+4);
//     }
// }
// public class CollectionDemo2{
//     public static void main(String[] args) {
//         A obj = new B();
//         obj.sum();
//     }
// }

import java.util.function.Predicate;
import java.util.function.Consumer;

public class CollectionDemo2{
    public static void main(String[] args) {
        Predicate<Integer>isEven = number -> number % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));
        Consumer<String> greet = greeting ->
        System.out.println(greeting);
        greet.accept("indhu");
    }
}
