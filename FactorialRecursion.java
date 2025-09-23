public class FactorialRecursion {
    public static int factorial(int n){
        if(n == 1 || n == 0){
        return n;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        int number = 5;
        System.out.println("factorial of " +number+ " is: " +factorial(number));
}
}
