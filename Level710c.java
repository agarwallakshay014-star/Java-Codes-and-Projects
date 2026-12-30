import java.util.*;

public class Level710c
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        int fact =1;
        int i =n;
        do 
        {
            fact = fact * i;
            i--;
        }while(i>0);

        System.out.println("Factorial of "+n +" is : "+fact);
    }
}