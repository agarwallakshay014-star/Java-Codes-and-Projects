import java.util.*;
public class Level77 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Last Value: ");
        int l = sc.nextInt();

        int sum =0;

        for (int i=1;i<=l;i++)
        {
            sum = sum +i;
        }
        System.out.println("sum is: "+sum);
    }
}