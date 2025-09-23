interface BasicAnimal {
    void eat();
    void sleep();
}
class Monkey {
    void jump() {
        System.out.println("jumpimng");
    }
    void bite(){
        System.out.println("biting");
    }
}
class human extends Monkey implements BasicAnimal {
   public void eat(){
        System.out.println("driving eat");
    }
     public void sleep(){
        System.out.println("sleeping");
    }
}


public class interface4 {
    public static void main(String args[]){
    human h = new human();
    h.jump();
    h.bite();
    h.eat();
    h.sleep();
}
}