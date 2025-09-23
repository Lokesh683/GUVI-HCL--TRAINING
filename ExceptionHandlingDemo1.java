public class ExceptionHandlingDemo1 {
    public static void main(String[] args) {
        int a =10;
        int b =10;
        int score[] = {23,24,25};
        try{
            int result = a/b;
            System.out.println(score[2]);
            System.out.println(result);
        }catch(ArithmeticException e){
            System.out.println("error While Arthametic opertaion");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bound");
        }catch(Exception e){
            System.out.println("Some other exception");
    }
}
}
