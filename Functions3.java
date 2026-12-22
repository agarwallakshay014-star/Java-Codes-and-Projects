import java.util.*;

public class Functions3
{
    public static int calculateMulti(int a , int b)
    {
    int Mul= a*b;
    return Mul;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter Value of b: ");
        int b = sc.nextInt();

        System.out.print("The Multiplication is : ");
        int Mul = calculateMulti(a,b);
        System.out.print(Mul);
    }


}