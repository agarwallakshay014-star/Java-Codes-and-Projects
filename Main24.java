import java.util.*;

class Main24
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Natural Number:");
        int n = sc.nextInt();

        int sum =0;
        int i=0;
        while(i<=n)
        {
            sum = i + sum;
            i++;
        }
        System.out.println("The Sum is : "+sum);
    }
}