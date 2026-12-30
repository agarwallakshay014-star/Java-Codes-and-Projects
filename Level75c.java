import java.util.*;
public class Level75c
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number : ");
        int n = sc.nextInt();

        System.out.println("Table of "+n+" : ");
        int i=0;
        do
        {
            System.out.println(n + " * "+i +" = "+(i*n));
            i++;
        }while(i<=10);
    }
}