import java.util.*;

public class Level28
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter value of First Variable: ");
        int a =sc.nextInt();

        System.out.print("Enter value of Second Variable: ");
        int b= sc.nextInt();

        int c;

        c=a;
        a=b;
        b=c;
       
        System.out.print("The Value after Swap two variable is a = "+a +" And b = "+b);
    }
}