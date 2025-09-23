// public class interface7 {
//     class Box {
//     int number;
//     double height, width, breadth;
//     Box() {
//         number = 0;
//         height = 0;
//         width = 0;
//         breadth = 0;
//     }
//     void setHeight(double h) {
//         height = h;
//     }

//     void setWidth(double w) {
//         width = w;
//     }

//     void setBreadth(double b) {
//         breadth = b;
//     }

//     // Method to calculate volume
//     double volume() {
//         return height * width * breadth;
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         // --- Using Setter Methods ---
//         System.out.println("=== Using Setter Methods ===");
//         Box box1 = new Box();
//         box1.number = 1;
//         box1.setHeight(10);
//         box1.setWidth(5);
//         box1.setBreadth(3);
//         System.out.println("Box " + box1.number + " Volume: " + box1.volume());

//         // --- Using Direct Initialization ---
//         System.out.println("\n=== Using Direct Initialization ===");
//         Box box2 = new Box();
//         box2.number = 2;
//         box2.height = 8;   // Direct assignment
//         box2.width = 4;
//         box2.breadth = 6;
//         System.out.println("Box " + box2.number + " Volume: " + box2.volume());

//         // --- Comparing Volumes ---
//         System.out.println("\n=== Volume Comparison ===");
//         if (box1.volume() > box2.volume()) {
//             System.out.println("Box " + box1.number + " has greater volume.");
//         } else if (box1.volume() < box2.volume()) {
//             System.out.println("Box " + box2.number + " has greater volume.");
//         } else {
//             System.out.println("Both boxes have equal volume.");
//         }
//     }
// }
// }
class Box{
public void add(int a,int b){
    System.out.println(a+b);
}
public void add(int a,int b,int c){
    System.out.println(a+b+c);
}
public void add(int a,int b,int c, int d){
    System.out.println(a+b+c+d);
}
public void add(int a,int b,int c,int d,int e){
    System.out.println(a+b+c+d+e);
}
 public void add(int a,int b,int c,int d,int e,int f){
    System.out.println(a+b+c+d+e+f);
}
}
public class interface7{
    public static void main(String[] args) {
        Box c=new Box();
        c.add(2,3);
        c.add(3,4,5);
        c.add(5,6,7,8);
    }
}

