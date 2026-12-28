import java.util.*;

public class Level55
{
    public static void main(String arsg[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.print("Enter Third Number: ");
        int c = sc.nextInt();

        if (a>b && a>c)
        {
            System .out.print("First Number is Greater!");
        }
        else if (b>a && b>c)
        {
            System.out.print("Second Number is Greater!");
        }
        else
        {
            System.out.print("Third Number is Greater!");
        }
    }
}