import java.util.*;

public class Level317
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        if (a>b)
        {
            System.out.print("First No. is Greater");

        }
        else
        {
            System.out.print("Second No. is Greater");
        }
    }
}