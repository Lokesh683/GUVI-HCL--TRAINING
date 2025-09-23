public class switchcondition {
    public static void main(String[] args) {
        int daynumber = 4; 
        String dayname=" ";
        switch (daynumber){
            case 1:
                dayname = "Monday";
            break;
            case 2:
                dayname = "Tuesday";
            break;
            case 3:
                dayname = "Wednesday";
            break;
            case 4:
                dayname = "Thursday";
            break;
            case 5:
                dayname = "Friday";
            break;
            case 6:
                dayname = "Saturday";
            break;
            case 7:
                dayname = "Sunday";
            break;
default:
    System.out.println("Invalid day number");
        }

        System.out.println("The day is: " + dayname);
    }
}