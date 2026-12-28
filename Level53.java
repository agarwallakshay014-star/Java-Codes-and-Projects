import java.util.*;

public class Level53 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Age: ");
        int Age = sc.nextInt();

        if (Age>=18)
        {
            System.out.print("Eligible for Vote");
        }
        else
        {
            System.out.print("Not Eligible for Vote");
        }
    }
}