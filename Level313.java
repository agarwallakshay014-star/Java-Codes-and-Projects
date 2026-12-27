import java.util.*;

public class Level313
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
    System.out.print("Enter Radius: ");
    Double r = sc.nextDouble();

    Double Area = 3.14 * r *r;

    System.out.print("The Area is : "+Area);
    }
}