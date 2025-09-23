public class Fibonacci {
    public static int Fibonacci(int n){
        if(n == 0) return 0;
        if(n == 1) return 1;
        return Fibonacci(n - 1) + Fibonacci(n - 2);
    }
    public static void main(String args[]){
        int n = 5;
        // Print numbers from 0 to n (forward)
        System.out.println("Forward:");
        for(int i = 0; i <= n; i++){
            System.out.print(i + " ");
        }
        System.out.println();

        // Print numbers from n to 0 (backward)
        System.out.println("Backward:");
        for(int i = n; i >= 0; i--){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}