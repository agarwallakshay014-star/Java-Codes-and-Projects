import java.util.*;

public class Level47  
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Principal: ");
        Double p = sc.nextDouble();

        System.out.print("Enter Rate: ");
        Double r = sc.nextDouble();

        System.out.print("Enter Time: ");
        Double t = sc.nextDouble();

        Double SI = (p*r*t)/100;
        System.out.print("The Simple Interest on Amount is : "+SI);
    }
}