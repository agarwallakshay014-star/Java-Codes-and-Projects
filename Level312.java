import java.util.*;

public class Level312
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter length: ");
        int len = sc.nextInt();

        System.out.print("Enter Breadth: ");
        int bre = sc.nextInt();

        int Area = len * bre;

        System.out.print("The Area is : "+Area);
    }
}