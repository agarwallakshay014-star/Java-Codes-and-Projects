import java.util.*;

public class Level37
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter value : ");
        int a = sc.nextInt();

        int res=1;

        for (int i=1;i<=3;i++)
        {
            res = res*a;
        }
        System.out.print("The Result is : "+res);

    }
}