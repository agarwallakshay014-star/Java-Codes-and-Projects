import java.util.*;

public class Level515
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Salary : ");
        Double salary = sc.nextDouble();

        Double tax;
        if (salary <=1000000)
        {
            tax = salary * (0.0/100.0);
        }
        else if (salary >=1000000 && salary <=3000000)
        {
            tax = salary * (18.0/100.0);
        }
        else
        {
            tax = salary * (30.0/100.0);
        }

        System.out.print("Income Tax on Salary is: "+tax);
    }
}