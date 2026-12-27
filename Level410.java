import java.util.*;

public class Level410
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Subject marks: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Subject marks: ");
        int b = sc.nextInt();

        System.out.print("Enter Third Subject marks: ");
        int c = sc.nextInt();

        System.out.print("Enter Fourth Subject marks: ");
        int d = sc.nextInt();

        System.out.print("Enter Fifth Subject marks: ");
        int e = sc.nextInt();

        System.out.print("\n");

        System.out.println("First Subject Marks is: "+a);
        System.out.println("Second Subject Marks is: "+b);
        System.out.println("Third Subject Marks is: "+c);
        System.out.println("Fourth Subject Marks is: "+d);
        System.out.println("Fifth Subject Marks is: "+e);

        int sum = a+b+c+d+e;

        System.out.println("\nSum is: "+sum);

        Double per = (a+b+c+d+e)/500.0*100.0;

        System.out.print("Percentage Score is : "+per);

    }
}