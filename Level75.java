import java.util.*;

public class Level75 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number: ");
        int t = sc.nextInt();

        System.out.println("Table of "+t+":");
        for ( int i=0 ; i<=10;i++)
        {
            int mul = t*i;
            System.out.println(t+" * "+i+" = "+mul);
        }

    }
}