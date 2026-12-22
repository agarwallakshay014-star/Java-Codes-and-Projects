import java.util.Scanner;

public class Exercise7
{
    public static void count(int p)
    {

        int positive =0;
        int negative =0;
        int zero=0;
        int i=1;
        while(i<=p)
        {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        if (n==0)
        {
            zero++;
        }
        else if (n<0)
        {
            negative++;
        }
        else 
        {
            positive++;
        } 
        i++;
    }
        System.out.println("Positive numbers: "+positive); 
        System.out.println("Negative numbers: "+negative);
        System.out.println("Zero's are: "+zero);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the No. of Input: ");
        int n= sc.nextInt();
        count(n);
    }
}