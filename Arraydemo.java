public class Arraydemo {
    public static void main(String[] args) {
        int numbers[] ={10,20,50,40};
        int marks[] = new int[4];
        marks[0] = 10;
        marks[1] = 30;
        marks[2] = 20;
        marks[3] = 40;
        //for(int i=0; i<marks.length; i++){
            //System.out.println(marks[i]);
            //for(int num: numbers){
              //  System.out.println(num);
             // int sum = 0;
             // for(int i=0;i<marks.length;i++){
              //  sum += numbers[i];
                //  System.out.println("sum of the numbers:" +sum);
                int max=Integer.MIN_VALUE;
               
                for( int i=0;i<marks.length;i++){
                    if(marks[i]>max){
                        max = numbers[i];
                    }
                }
                System.out.println(max);
                }
            }
        