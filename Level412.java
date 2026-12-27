import java.util.*;

public class Level412 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First value: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Value: ");
        int b = sc.nextInt();

        int c;

        c=a;
        a=b;
        b=c;

        System.out.println("\nThe Value After Swap is,  \na = "+a+"\nb = "+b);
    }
}