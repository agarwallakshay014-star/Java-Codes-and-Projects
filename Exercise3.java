import java.util.*;

public class Exercise3
{
    public static void  printGreater(int a, int b)
    {
        if (a>b)
        {
            System.out.print(a);
        }
        System.out.print(b);
        
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Value : ");
        int a = sc.nextInt();

        System.out.print("Enter Second value: ");
        int b = sc. nextInt();
        System.out.print("The Greater is : ");
       printGreater(a, b);
    }


}