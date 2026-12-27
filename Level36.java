import java.util.*;

public class Level36 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a : ");
        int a = sc.nextInt();

        int res =1;

        for (int i=1; i<=2;i++)
        {
            res = res*a;

        }
        System.out.print("The result is : "+res);
    }
}