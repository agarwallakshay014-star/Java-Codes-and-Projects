import java.util.*;

public class Level314
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Side: ");
        int s = sc.nextInt();

        int Perimeter = 4 *s;

        System.out.print("The Perimeter is : "+Perimeter);
    }
}