import java.util.*;

public class Level311
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Amount: ");
        int p=sc.nextInt();

        System.out.print("Enter rate: ");
        Double r = sc.nextDouble();

        System.out.print("Enter Time: ");
        Double t = sc.nextDouble();

        double c = p*Math.pow(1.0+r/100.0,2);
        
       


        System.out.print("The Simple Interest is: "+c);

    }
}