// class Car{
//     private int wheel;
//     private int light;
//     private String color;
//     private String size;
//     public Car(int wheel, int light, String color, String size){
//         this.wheel = wheel;
//         this.light = light;
//         this.color = color;
//         this.size = size;
//     }
//     public void display(){
//         System.out.print("my car has " + wheel + " wheels, " + light + " lights, color is " + color + " and size is " + size);
//     }
// }
// public class cardemo {
//     public static void main(String[] args) {        
//         Car mycar = new Car(4, 2, "red", "medium");
//         mycar.display();
//     }
// }
abstract class Phone {
    abstract void on();
    abstract void name();
}
class Smartphone extends Phone {
    void on() {
        System.out.println("Turning on the smartphone");
    }
    void name() {
        System.out.println("This is a smartphone");
    }
}