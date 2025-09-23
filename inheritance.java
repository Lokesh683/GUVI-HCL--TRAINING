// class GrandFather {
//     public void info() { 
//         System.out.println("I'm the parent class");
//     }
// }

// class Father extends GrandFather {
//     public void info() { 
//         System.out.println("I'm the child class");
//     }
// }

// public class inheritance {
//     public static void main(String[] args) {
//         Father f = new Father();
//         f.info();
        
//         GrandFather g = new GrandFather();
//         g.info(); 
//     }
// }
class GrandFather {
    public GrandFather() {
        System.out.println("comstructor from GrandFather class");
    }
    public void info() {
        System.out.println("i. am the parent class");
    }
}
class Father extends GrandFather {
    public Father() {
        System.out.println("constructor from Father class");
    }
    public void myproperty() {
        System.out.println("i will give you my property to my childrens");
    }
}
public class inheritance {
    public static void main(String[] args) {
        GrandFather g1 = new GrandFather();
}
}