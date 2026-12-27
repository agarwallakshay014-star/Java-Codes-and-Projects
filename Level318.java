import java.util.*;

public class Level318
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        int sum = a+b;
        int sub = a-b;
        int mul = a*b;
        int div = a/b;
        int rem = a%b;

        System.out.println("The Addition is: "+sum);
        System.out.println("The Substraction is : "+sub);
        System.out.println("The Multiplication is : "+mul);
        System.out.println("The Divison is : "+div);
        System.out.println("The Remainder is : "+rem);
    }
}