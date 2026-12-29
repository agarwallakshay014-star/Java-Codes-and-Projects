import java.util.*;

public class Level512
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        if (n%5==0 && n%11==0)
        {
            System.out.print("Divisible");
        }
        else
        {
            System.out.print("Not Divible");
        }

    }
}