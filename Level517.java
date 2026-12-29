import java.util.*;

public class Level517 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Side: ");
        double a = sc.nextDouble();

        System.out.print("Enter Second Side: ");
        double b = sc.nextDouble();

        System.out.print("Enter Third Side: ");
        double c = sc.nextDouble();

        if (a>0 && b>0 && c >0 && (a+b>c) && (b+c>a) && (c+a>b))
        {
            if (a==b && b==c )
            {
                System.out.print("Equilateral Triangle!");
            }
            else if (a==b || b==c || c==a)
            {
                System.out.print("Isosceles Triangel!");
            }
            else
            {
                System.out.print("Scalene Triangle!");
            }

        }
        else
        {
            System.out.print("Invalid Triangle!");
        }
    }
}