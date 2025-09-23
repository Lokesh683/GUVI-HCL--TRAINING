public class StringDemo {
    public static boolean palindome(String str) {
        // String name = "Sri Indu";
        // String firstname = new String("LOkesh");
        // System.out.println(name.length());
        // System.out.println(name.toUpperCase().trim());
        // System.out.println(name.charAt(7));
        // System.out.println(name.indexOf("u"));
        // System.out.println(name.replace("Indu","college"));
    //     StringBuffer name = new StringBuffer("lokesh");
    //     name.append(" kushi");
    //     System.out.println(name);
    //     StringBuilder collegename = new
    //     StringBuilder("sri indu");
    int left = 0;
    int right = str.length()-1;
    while (left<right){
        if (str.charAt(left)!=str.charAt(right)){
            return false;
        }
        left++;
        right--;
        
        
    }
    return true;
    }
    public static void main(String[] args) {
        String str = "maadam";
      if(palindome(str)){
        System.out.println("it is a palindrome");
      }  
      else{
        System.out.println("it is not a palindrome");
    }
}
}

 