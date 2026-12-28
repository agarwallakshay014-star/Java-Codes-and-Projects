import java.util.*;

public class Level54 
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
            System.out.print("First Number is Greater");
        }
        else if (b>a)
        {
            System.out.print("Second Number is Greater");
        }
        else
        {
            System.out.print("Both are Equal");
        }
    }
}