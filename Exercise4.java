import java.util.*;

public class Exercise4
{
    public static double circumference(double r)
    {
        double rr = 2.0*(22.0/7.0)*r;
        return rr;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the value of Radius: ");
        double r = sc.nextDouble();

        System.out.print("The Circumference of Circle is : "+circumference(r));
    }
}