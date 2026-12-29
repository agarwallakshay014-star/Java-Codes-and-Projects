import java.util.*;

public class Level518
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter Experience: ");
        int exp = sc.nextInt();

        double bonus;

        if (exp>0 && exp<=5)
        {
            bonus = salary*(10.0/100.0);
        }
        else if (exp>5 && exp<=10)
        {
            bonus = salary*(25.0/100.0);
        }
        else
        {
            bonus = salary*(50.0/100.0);
        }

        System.out.print("Bonus is : "+bonus);

    }
}

