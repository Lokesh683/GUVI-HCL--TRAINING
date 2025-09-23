// class Student {
//     int rollno;
//     String name;
//     static String college ="sri indu";
//     public Student(int r,String n) {
//         rollno = r;
//         name = n;
//     }
//     public void displayinfo() {
//         System.out.println("my name is " + name + " my rollno is " + rollno + " ans i am from" + college + "college")
//     }
// }
// public class inheritancedemo { 
//     public static void main(String[] args) {
          
// }
// // }
// class Student {
//     int rollno;
//     public Student(int rollno) {
//         this.rollno = rollno;
//     }
//     public int getrollno() {
//         return rollno;
//     }
// }
class Grandfather {
    public void info() {
        System.out.println(" i am the partner class");
    }
}
class Father extends Grandfather {
    public void info() {
        System.out.println("i am the child class");
    }
}
public class thisAnadsuperdemo {
    public static void main(String[] args){
        Father f = new Father();
        f.info();
    }
}