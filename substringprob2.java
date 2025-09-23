public class substringprob2 {
    public static void printallsubstring(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                System.out.println(str.substring(i, j));
            }
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        printallsubstring(str);
    }
}
