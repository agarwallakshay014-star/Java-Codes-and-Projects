import java.util.*;

public class Level35
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter value of a : ");
        int a = sc.nextInt();

        System.out.print("Enter the value of b : ");
        int b= sc.nextInt();

        int rem = a%b;

        System.out.print("The Remiander is : "+rem);
    }
}