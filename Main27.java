import java.util.*;

class Main27
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Number: ");
        int n= sc.nextInt();
        System.out.println("The table of "+n+" is: ");
        for (int i=0;i<=10;i++)
        {
            int a = i*n;
            System.out.println(n+"*"+i+"="+a);
        }
    }
}