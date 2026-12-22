import java.util.*;

public class Functions2
{
    public static int calculateSub(int a,int b)
    {
        int diff=a-b;
        return diff;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter Value of b : ");
        int b = sc.nextInt();
        System.out.print("The Difference is : ");

        int diff = calculateSub(a,b);
        System.out.print(diff);

    }
}