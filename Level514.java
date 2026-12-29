import java.util.*;

public class Level514
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Unit Consumption: ");
        int con = sc.nextInt();

        System.out.print("Enter Unit Chrges:  ");
        int unit = sc.nextInt();

        int bill = con*unit;

        System.out.print("Bill Amount is : "+bill);
    }
}