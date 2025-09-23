// public class ExceptionHandlingDemo2 {
//     public static void main(String[] args) {
//         String s1 = null;
//         try {
//             System.out.println(s1.length());
//         }catch (NullPointerException e) {
//             System.out.println("Null Pointer Exception occurred");
//         }catch (Exception e) {
//             System.out.println("Exeception occured");
//         }
//     }
// }

// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.io.IOException;

// public class ExceptionHandlingDemo2 {
//     public static void main(String[] args) {
//         // checked exception
//         String fileName = "myfile.txt";
//         try(FileReader reader = new FileReader(fileName));
//         BufferedReader read = new
//         BufferedReader(reader);
//     }{
//         String line;
//         while((line = read.readLine()) != null){
//             System.out.println(line);

//         }
//     }
// }
// public class ExceptionHandlingDemo2 {
//     public static void checkage(int age){
//         if(age < 18){
//             throw new ArithmeticException("Person is not eligible to vote");
//         }else{
//                 System.out.println("Person is eligible to vote");
//             }
//         }
// public static void main(String[] args) {
//     int age = 17;
//     try{
//         checkage(age);
//     }catch(ArithmeticException e){
//         System.out.println("Exception occured: " + e.getMessage());
// }
// }
// }
// public class ExceptionHandlingDemo2 {
//     public static int divide(int a, int b) throws ArithmeticException{
//         return a/b;
//     }
//     public static void main(String[] args) {
//         int a = 20;
//         int b = 0;
//         try{
//             int result = divide(a,b);
//             System.out.println(result);
//         }catch(ArithmeticException e){
//             System.out.println("Exception occured: " + e.getMessage());
//         }
//     }
// }
public class Divide {
    public static int divide(int a,int b)
    throws ArithmeticException{
        return a/b;
    }
}
    public static void main(String[] args) {
        int numerator[] = {10,20,30,40,50};
        int denominator[] = {2,0,5,0,10};
        for(int i=0; i<numerator.length; i++){
            divide(numerator[i], denominator[i]);
    }
}
    
