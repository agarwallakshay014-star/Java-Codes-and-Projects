import java.util.*;

public class Level75b 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int i=0;
        System.out.println("\nTable of "+n+" : ");
        while(i<=10)
        {
            System.out.println(n + " * "+ i+" = "+(i*n));
            i++;
        }
    }
}