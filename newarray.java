import java.util.Scanner;

public class newarray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the size of the array");
        int size = sc.nextInt();
        int numbers[]= new int[size];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<size;i++){
            numbers[i] = sc.nextInt();
        }
        System.out.println("The elements of the array are:");
        for(int i=0;i<size;i++){
        System.out.println(numbers[i]);
        }
       // int numbers[] ={20,30,73,44};
        //int target = 22;
        //for(int i=0;i<numbers.length;i++){
           // if(numbers[i]==target){
             //   System.out.println(i);
            //}
         //else{
           //     System.out.println("not found");
            //}
       // }
    }
}
