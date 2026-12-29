import java.util.*;

public class Level520
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        
        double balance = 25000;
        double maxLimit = 20000;
        double minBalance = 1000;

         System.out.print("Enter Amount to Withdrawal:");
        double amount = sc.nextDouble();

        if (amount <=0)
        {
            System.out.print("Amount Entered is Invalid!!");
        }
        else if (amount > maxLimit)
        {
            System.out.println("Amount Entered is Higher than Daily Limit" );
            System.out.println("Daily Limit is "+maxLimit);
        }
        else if (amount%100 !=0)
        {
            System.out.print("Enter Amount in Multiplication of 100's");
        }
        else
        {
            System.out.println("Withdrawal Successful!!");
            System.out.println("Remaining Balance "+(balance-amount));
        }

    }
}