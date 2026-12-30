import java.util.*;
public class Level77c
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Last Value: ");
        int n = sc.nextInt();
        int i=1;
        int sum = 0;
        do 
        {
            sum = sum + i;
            i++;
        }while(i<=n);
        System.out.print("Sum is: "+sum);
    }
}