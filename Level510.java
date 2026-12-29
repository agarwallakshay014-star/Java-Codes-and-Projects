import java.util.*;

public class Level510 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (marks>=33)
        {
            System.out.print("Passed!");
        }
        else 
        {
            System.out.print("Failed!");
        }
    }
}