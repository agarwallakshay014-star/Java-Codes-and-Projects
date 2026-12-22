import java.util.*;

public class Exercise5
{
    public static void printVote(int n)
    {
        if (n>=18)
        {
            System.out.print("Eligible for Vote");
        }
        else
        {
            System.out.print("Not Eligible for Vote");
        }
    }

    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Age: ");
        int n = sc.nextInt();

        printVote(n);
    }
}