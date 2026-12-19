import java.util.*;

class Main23
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Natural Number: ");
        int n= sc.nextInt();

        int sum =0; 

        for (int i=0;i<=n;i++)
        {
            sum = sum +i;
        }
        System.out.println("The Sum is : "+sum);
    }
}