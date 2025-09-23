abstract class Pens{
    abstract void write();
    abstract void refill();
}
class pen{
    void write(){
        System.out.println("writing");
    }
    void refill(){
        System.out.println("refilling");
    }
    void changenib(){
        System.out.println("changing nib");
    }
}

public class interface3 {
    public static void main(String args[]){
        pen p = new pen();
        p.write();
        p.refill();
        p.changenib();
    }
}
