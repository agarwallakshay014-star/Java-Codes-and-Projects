import java.util.*;

public class Level51 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number: ");
        int n= sc.nextInt();

        if (n>0)
        {
            System.out.print("Positive");
        }
        else if (n==0)
        {
            System.out.print("Zero");
        }
        else
        {
            System.out.print("Negative");
        }
            
    }
}