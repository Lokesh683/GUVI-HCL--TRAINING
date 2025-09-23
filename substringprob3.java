public class substringprob3 {
    public static void togglexharacters(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            boolean flag = false;
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
              
                ch = (char) (ch - 'a' + 'A');
                flag = true;
            
        
    }
}
}
