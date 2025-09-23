abstract class telephone {
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}
class smartTelephone extends  telephone {
    public void ring(){
        System.out.println("ringing");
    }
    public void lift(){
        System.out.println("lifting");
    }
    public void disconnect(){
        System.out.println("disconnecting");
    }
}


public class interface5 {
    public static void main(String args[]){
    telephone t= new smartTelephone();
    t.ring();
    t.lift();
    t.disconnect(); 
}
}
