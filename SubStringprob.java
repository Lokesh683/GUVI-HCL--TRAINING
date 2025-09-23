import java.util.Scanner;

public class SubStringprob {
    public static void countvowelAndConsonant(String str){
        int vowel = 0;
        int consonant = 0;
        for(int i=0;i<str.length();i++){
            char ch =str.charAt(i);
            str = str.toLowerCase();
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowel++;
            }
            else if(ch >= 'a' && ch <='z'){
                consonant++;
            }
            }
             System.out.println("consonants are: "+consonant + "and vowels are: "+vowel);
        }
       
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a string:");
        String str = sc.nextLine();
        countvowelAndConsonant(str); 
        
    }
}

