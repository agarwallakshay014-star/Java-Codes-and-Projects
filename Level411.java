import java.util.*;

public class Level411 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Degree in Celsius: ");

        Double c = sc.nextDouble();

        Double f = (c*1.8)+32.0;

        System.out.print("Degree in Fahrenheit is : "+f);
        
    }
}