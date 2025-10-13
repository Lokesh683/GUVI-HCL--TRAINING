import java.util.*;
public class MaxElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int firstMax=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(arr[i]>firstMax){
                secondMax=firstMax;
                firstMax=arr[i];
            }
            if(arr[i]>secondMax && arr[i]<firstMax) secondMax=arr[i];
        }

        System.out.println("First max is:"+ firstMax);
        System.out.println("second max is:"+ secondMax);

        sc.close();
    }
    
}
