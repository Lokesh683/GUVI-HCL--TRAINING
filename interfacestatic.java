import first.hii;
interface Habit{
    void sleeping();
    default void running(){
        System.out.println("I am running");
    }
    static void hunting(){
        System.out.println("I am hunting");
    }
}
class Tiger implements Habit{
    public void sleeping(){
        System.out.println("I am sleeping");
    }
}
public class interfacestatic {
    public static void main(String[] args) {
        Tiger t=new Tiger();
        t.sleeping();
        t.running();
        Habit.hunting();    
    }
}
