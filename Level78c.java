import java.util.*;

public class Level78c
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Last value: ");
        int n = sc.nextInt();
        
        int sum =0;
        int i = 1;
        do 
        {
           if (i%2==0)
           {
            sum = sum +i;
           }
           i++;

           
        }while(i<=n);
        System.out.println("Sum is: "+sum);
    }
}