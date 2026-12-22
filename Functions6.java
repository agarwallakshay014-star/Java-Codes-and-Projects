import java.util.*;

public class Functions6
{
    public static int calMul(int a ,int b)
    {
        int Mul = a*b;
        return Mul;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter Value of b: ");
        int b = sc.nextInt();

        System.out.print("The Output is : "+calMul( a, b));
    }
}