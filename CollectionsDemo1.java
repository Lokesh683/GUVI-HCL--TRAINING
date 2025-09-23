// import java.util.ArrayList;
// import java.util.Iterator;

// public class CollectionsDemo1 {
//     public static void main(String[] args) {
//         ArrayList<Integer> number = new ArrayList<>();
//         number.add(50);
//         number.add(60);
//         number.add(70);
//         number.add(80);
//         number.add(90);
//         Iterator<Integer> itr = number.iterator();
//         while (itr.hasNext()) {
//             System.out.println(itr.next());
//         }
//         for(int num: number){
//             System.out.println(num);
//         }
//     }
// }

// import java.util.LinkedList;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         LinkedList<String>customers = new LinkedList<>();
//         customers.add("Lokesh");
//         customers.add("vinay");
//         customers.add("kumar");
//         customers.add("sai");
//         System.out.println("customers in the list: " + customers);
//         customers.add(2,"Ravi");
//         System.out.println("After adding Ravi: " + customers);
//         String firstcustomer = customers.getFirst();
//         System.out.println("First customer: " +firstcustomer);
//         System.out.println(customers.set(2,"Ajay"));
//         System.out.println("customers in the list: " + customers);
//         customers.remove(0);
//         System.out.println("After removing Ajay: " + customers);
//     }
// }

// import java.util.HashSet;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         HashSet<String>uniqueAttendence = new HashSet<>();
//         uniqueAttendence.add("Lokesh");
//         uniqueAttendence.add("vinay");
//         uniqueAttendence.add("kumar");
//         uniqueAttendence.add("Lokesh");
//         uniqueAttendence.add("sai");
//         System.err.println("unique Attendence in the list: " + uniqueAttendence);
//         System.out.println(uniqueAttendence.size());
//         System.out.println(uniqueAttendence.contains("kumar"));
//         for(String name : uniqueAttendence){
//             System.out.println(name);
//         }
//     }
// }

// import java.util.LinkedHashSet;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         LinkedHashSet<String>orderedAttendence = new LinkedHashSet<>();
//         orderedAttendence.add("Lokesh");
//         orderedAttendence.add("vinay");
//         orderedAttendence.add("kumar");     
//         orderedAttendence.add("Ajay");
//         System.out.println("ordered Attendence in the list: " + orderedAttendence);
//     }
// }

// import java.util.TreeSet;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         TreeSet<Integer>uniqueattendence = new TreeSet<>();
//         uniqueattendence.add(50);
//         uniqueattendence.add(60);
//         uniqueattendence.add(70);   
//         uniqueattendence.add(80);
//         System.out.println("unique attendence in the list: " + uniqueattendence);
//         System.out.println(uniqueattendence.first());
//         System.out.println(uniqueattendence.last());
//         System.out.println(uniqueattendence.headSet(70));
//         System.out.println(uniqueattendence.tailSet(60));
//         System.out.println(uniqueattendence.subSet(60, 80));
//         System.out.println(uniqueattendence.contains(90));
//         System.out.println(uniqueattendence.isEmpty());
//         System.out.println(uniqueattendence.size());
//         System.out.println(uniqueattendence.remove(70));
//         System.out.println("After removing 70: " + uniqueattendence);
//     }
// }

// import java.util.HashMap;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         HashMap<String,String> name = new HashMap<>();
//         name.put("A", "Lokesh");
//         name.put("B", "Vinay");
//         name.put("C", "Kumar");
//         System.out.println("Names in the list: " + name);
//         System.out.println(name.get("B"));
//         name.put("B", "Ravi");
//         System.out.println("After updating B: " + name);
//         name.remove("C");
//         System.out.println("After removing C: " + name);
//         System.out.println(name.containsKey("A"));
//         System.out.println(name.containsValue("Kumar"));
//         System.out.println(name.isEmpty());
//         System.out.println(name.size());
//         for(String key : name.keySet()){
//             System.out.println("Key: " + key + ", Value: " + name.get(key));    
//         }
//     }
// }

// import java.util.LinkedList;
// import java.util.Queue;

// public class CollectionsDemo1{
//     public static void main(String[] args) {
//         Queue<String>customer = new LinkedList<>();
//         customer.add("lokesh");
//         customer.add("Hulk");
//         customer.add("THor");
//     System.out.println("The customers are : " + customer);

//     }
// }

import java.util.LinkedList;
import java.util.Queue;

public class CollectionsDemo1{
    public static void main(String[] args) {
      class Patient{
        String name;
        int age;
        String disease;

        Patient(String name, int age, String disease){
            this.name = name;
            this.age = age;
            this.disease = disease;
        }
      }
    }
}
public class CollectionsDemo1{
    public static void main(String args[]){
        
    }
    
}