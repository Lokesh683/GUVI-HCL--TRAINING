public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        int a = 20;
        int b = 0;
        try {
            int result = a/b;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("error While Arthametic opertaion");
        }
        System.out.println("Hello world");
        }
}
