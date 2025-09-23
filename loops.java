import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.println("enter teh range for the numbers to print");
        int n=num.nextInt();
        for(int i=0;i<n+1;i++){
            System.out.println(i);
        }
    }
    
}
