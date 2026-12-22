import java.util.*;

public class Functions5
{
    public static int calculateRemainder(int a , int b)
    {
        int rem = a%b;
        return rem;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        System.out.print("The Result is : ");

        int rem = calculateRemainder(a,b);
        System.out.print(rem);
    }
}