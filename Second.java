// public class ClassDemo {
//     public static void main(String[] args) {
//         Home h1 = new Home(3,90,"bluee");        
//         Home h2 = new Home(3,900,"grenn"); 
//         System.out.println(h1.rooms+" "+h1.color+" "+h1.doors);     
//         System.out.println(h2.rooms+" "+h2.color+" "+h2.doors);     
//     }
// }
// class Home{
//     int rooms;
//     int doors;
//     String color;
//     public Home(int rooms,int doors,String color){
//         this.rooms=rooms;
//         this.doors=doors;
//         this.color=color;
//     }
// }
class Employee {
    int id;
    String name;
    int salary;
    void printdetails(){
        System.out.println("my name is" + name + "my id is " + id + "my salary is " + salary);
    }
    
}
public class Second{
    public static void main(String[] args) {
        
        Employee Rahul = new Employee();
        Rahul.id = 12;
        Rahul.name = "Rahul";
        Rahul.salary = 12000;
        System.out.println(Rahul.id);
        System.out.println(Rahul.name);
        System.out.println(Rahul.salary);
         Rahul.printdetails();

    }
}