import java.util.*;

public class Level56
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Year: ");
        int y = sc. nextInt();

        if ((y%4==0 && y%100!=0) || (y%400==0))
        {
            System.out.print("Leap Year!!");
        }
        else
        {
            System.out.print("Not a Leap Year!!");
        }
    }
}