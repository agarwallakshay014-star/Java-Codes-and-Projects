import java.util.*;

public class Exercise1
{
    public static int printAverage(int a , int b, int c)
    {
        int Avg = (a+b+c)/3;
        return Avg;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();

        System.out.print("Enter the value of b: ");int b = sc.nextInt();

        System.out.print("Enter the value of c : ");
        int c = sc.nextInt();

        System.out.print("The Average is : "+printAverage(a,b,c));
    }
}