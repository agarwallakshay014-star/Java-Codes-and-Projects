import java.util.*;

public class Level414 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Seconds: ");
        int s = sc.nextInt();

        int h = s/(60*60);
        int m = s%3600/60;
        int se = s%3600%60;

        System.out.print("Time is: "+h+"h "+m+"s "+se+"s");

    }
}