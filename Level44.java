import java.util.*;

public class Level44 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Length: ");
        int length = sc.nextInt();

        System.out.print("Enter Breadth: ");
        int breadth = sc.nextInt();

        int Area = length * breadth;

        System.out.print("Area is: "+Area);
    }
}