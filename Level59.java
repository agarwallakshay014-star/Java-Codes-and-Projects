import java.util.*;

public class Level59 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if (age>=18)
        {
            System.out.print("Eligible for Driving Licence!");
        }
        else
        {
            System.out.print("Not Eligible for Driving Licence!");
        }
    }
}