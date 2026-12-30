public class Recursion4
{
    public static void Calculate(int n)
    {
        if (n>20)
        {
            return;
        }
        System.out.println(n);
        Calculate(n*2);
    }
    public static void main(String args[])
    {
        int n =1;
        Calculate(n);
    }
}