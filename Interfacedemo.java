interface Bike {
    void applyBrake(int decrement);
    void speedup(int increment);
}
    interface horn extends Bike {
    void on();
    void off();
}

class pulsar implements horn {
    int speed=10;
   public void speedup(int increment) {
        speed = speed + increment;
    }
   public void applyBrake(int decrement) {
        speed = speed - decrement;
    }
    public void on(){
        System.out.println("horn is on");
    }
    public void off(){
        System.out.println("horn is off");
    }
}
public class Interfacedemo {
    public static void main(String[] args){
        pulsar p1 = new pulsar();
        p1.speedup(20);
        System.out.println(p1.speed);
        p1.applyBrake(10);
        System.out.println(p1.speed);
        p1.on();
        p1.off();
    }
}