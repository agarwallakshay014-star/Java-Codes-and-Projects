public class Recursion7
{
    public static void factorial(int i, int n, int fact)
    {
        if (n==0)
        {
            System.out.println(fact);
            return;
        }
        fact = fact *n;
        factorial(i,n-1,fact);
    }
    public  static void main (String args[])
    {
        factorial(1,5,1);
    }
}