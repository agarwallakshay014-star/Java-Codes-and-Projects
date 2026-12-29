import java.util.*;

public class Level513
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        if ((n>=100 && n<=999) || (n<=-100 && n>=-999))
        {
            System.out.print("Three Digit Number!");
        }
        else
        {
            System.out.print("Not a Three Digit Number!");
        }
    }
}