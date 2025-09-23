import java.util.*;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter size of the array: ");
        int n=sc.nextInt();
        System.out.print("Enter array elements: ");
        int []arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        Arrays.sort(arr);
        // int i=0;
        // int j=n-1;
        // while(i<j){
        //     swap(arr,i,j);
        //     i++;
        //     j--;
        // }




        System.out.print("Reversed array is: ");

        // for(int ele:arr){
        //     System.out.print(ele+" ");
        // }

        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }


    }

    public static void swap(int arr[],int start,int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
    
}
