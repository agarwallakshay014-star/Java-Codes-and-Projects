import java.util.*;

public class Level413 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Distance in Kilometers: ");
        Double km = sc.nextDouble();

        Double m = km*1000;

        System.out.print("Distance in Meters is : "+m);

    }
}