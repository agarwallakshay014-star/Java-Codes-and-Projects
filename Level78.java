import java.util.*;

public class Level78 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Last value: ");
        int l = sc.nextInt();

        int sum =0;
        for (int i=1;i<=l;i++)
        {
            if (i%2==0)
            {
                sum = sum +i;
            }
            
        }
        System.out.println("Sum is : "+sum );
    }
}