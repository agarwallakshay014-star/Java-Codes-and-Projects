import java.util.*;

public class Level516
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Side: ");
        Double a = sc.nextDouble();

        System.out.print("Enter Second Side: ");
        Double b = sc.nextDouble();

        System.out.print("Enter Third Side: ");
        Double c = sc.nextDouble();

        if (a>0 && b>0 && c>0 && (a+b>c) && (b+c>a) && (c+a >b))
        {
            System.out.print("Valid Triangle!");
        }
        else
        {
            System.out.print("Invalid Triangle!");
        }


    }
}