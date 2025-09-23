public class RecursionDemo {
    public static int addIntegers(int n){
        if(n == 1) return 1;
        return n + addIntegers(n - 1);
    } 
    public static void main(String args[]){
        int n = 50;
        System.out.println(addIntegers(n));
    }
}
