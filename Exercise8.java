import java.util.*;

public class Exercise8
{
    public static int calPower(int a, int b)
    {
        int res =1;
        for (int i=1;i<=b;i++)
        {
             res = res*a;
        }
        return res;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Number: ");
        int a = sc.nextInt();

        System.out.print("Enter the Power: ");
        int b= sc.nextInt();
        
        System.out.print("The Result is: "+calPower(a, b));
        
    }
}