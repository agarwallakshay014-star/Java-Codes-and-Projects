import java.util.*;

public class Level45
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Radius: ");
        Double r = sc.nextDouble();

         r = 3.14*r*r;

        System.out.print("Area is : "+r);
    }
}