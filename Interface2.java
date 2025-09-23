interface wifi {
    void usewifi();
}
interface DataNetwork{
    void usemydata();
}
interface Gps {
    void usegps();
}
class Phone{
    public void startMyPhone(){
        System.out.println("phone is starting");
    }
    public void CallMyPhone(){
        System.out.println("calling my friend");
    }
}
class iphone extends Phone implements wifi, DataNetwork, Gps {
    public void usewifi(){
        System.out.println("using wifi");
    }
    public void usemydata(){
        System.out.println("using Data");
    }
    public void usegps(){
        System.out.println("gps is connected");
    }
}
public class Interface2 {
    public static void main(String args[]){
        iphone i = new iphone();
        i.usewifi();
        i.usemydata();
        i.usegps();
    }
}
