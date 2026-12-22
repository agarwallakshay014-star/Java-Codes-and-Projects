import java.util.*;

public class Functions4
{
    public static int calculateDivison(int a , int b)
    {
        int Div = a/b;
        return Div;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter value of b : ");
        int b = sc.nextInt();
        System.out.print("The Result is: ");

        int Div = calculateDivison(a,b);
        System.out.print(Div);
    }

}