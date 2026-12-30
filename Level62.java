import java.util.*;

public class Level62 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Day number: ");
        int d = sc.nextInt();

        switch (d)
        {
            case 1 : System.out.print("Monday");
            break;

            case 2 : System.out.print("Tuesday");
            break;

            case 3: System.out.print("Wednesday");
            break;

            case 4 : System.out.print("Thursday");
            break;

            case 5 : System.out.print("Friday");
            break;

            case 6 : System.out.print("Saturday");
            break;

            case 7 : System.out.print("Sunday");
            break;

            default : System.out.print("Choose Number b/w 1 to 7");
        }
    }
}