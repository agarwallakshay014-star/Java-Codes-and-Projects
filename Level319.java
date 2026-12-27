import java.util.*;

public class Level319
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Amount : ");
        int amount = sc.nextInt();

        System.out.print("Enter Discount: ");
        int Discount = sc.nextInt();

        Double Bill = amount-amount*(Discount/100.0);

        System.out.print("The Bill is: "+Bill);
    }
}