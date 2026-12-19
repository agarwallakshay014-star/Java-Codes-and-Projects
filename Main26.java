import java.util.*;
class Main26
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Natural Number : ");
        int n= sc.nextInt();

        int sum =0;

        for (int i=0;i<=n;i++)
        {
            sum +=i;

        }
        System.out.print("The Sum is : "+sum);
    }
}