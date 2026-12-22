import java.util.*;

public class Functions7
{
    public static void calFact(int n)
    {
        if (n<1)
        {
            System.out.print("Invalid Number");
           return ;
            
        }
        int factorial=1;
        for (int i=n;i>=1;i--)
        {
            factorial = factorial *i;
        }
            System.out.print(factorial);
        return ;
        
    }public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value : ");
        int n= sc.nextInt();
        System.out.print("The Output is: ");
       calFact(n);
    }
}