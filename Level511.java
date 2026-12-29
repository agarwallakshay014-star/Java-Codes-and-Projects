import java.util.*;

public class Level511
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Percentage: ");
        int per = sc.nextInt();

        if (per>=90 && per<=100)
        {
            System.out.print("Grade A");
        }
        else if (per>=80 && per<90)
        {
            System.out.print("Grade B");
        }
        else if (per>=70 && per<80)
        {
            System.out.print("Grade C");
        }
        else if (per>=60 && per<70)
        {
            System.out.print("Grade D");
        }
        else if (per>=33 && per<60)
        {
            System.out.print("Grade E");
        }
        else if (per>=0 && per<33)
        {
            System.out.print("Grade F");
        }
        else 
        {
            System.out.print("Please Enter Correct Percentage!");
        }
    }
}