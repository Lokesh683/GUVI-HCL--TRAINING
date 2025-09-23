import java.util.Scanner;


//aaabbbbcc -> a3b4c2
public class CompressString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    System.out.println("Enter the string: ");
    String str=sc.nextLine();
    StringBuilder ans=new StringBuilder();
    int count=1;
    for(int i=0;i<str.length()-1;i++){
        if(str.charAt(i)==str.charAt(i+1)){
            count++;
        }else{
            if(count>1)
            ans.append(str.charAt(i)+""+count);
            else
            ans.append(str.charAt(i)+"");
            
            count=1;
        }
    }

    ans.append(str.charAt(str.length()-1)+""+count);
    System.out.println(ans);
}
    
}

