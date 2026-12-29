
public class Recursion2
{
    public static void printNumber(int n)
    {
        if (n==0)
        {
            return;
        }
        System.out.println(n);
        printNumber(n-2);
    }
    public static void main(String args[])
    {
        int n =20;
        printNumber(n);
    }
}