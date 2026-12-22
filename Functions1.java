import java.util.*;
public class Functions1
{
    public static int calculateSum(int a, int b)
    {
         int Sum = a+b;
        return Sum;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the value of a : ");
        int a= sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        System.out.print("Sum is : ");
        
        int Sum =calculateSum(a,b);
        System.out.print(Sum);
    }
}