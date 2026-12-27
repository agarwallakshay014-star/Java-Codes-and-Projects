import java.util.*;

public class Level320
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Basic Salary: ");
        int salary = sc.nextInt();

        System.out.print("Enter Allowness: ");
        int allowness = sc.nextInt();

        System.out.print("Enter Deduction Tax: ");
        int deduction = sc.nextInt();

        int Final_salary  = salary+allowness-deduction;

        System.out.print("The Final salary: "+Final_salary);
    }
}