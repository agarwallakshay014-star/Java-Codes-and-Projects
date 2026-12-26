import java.util.*;

public class Level12
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Your Name: ");
        String name= sc.next();

        System.out.print("Enter Your Age: ");
        int Age = sc.nextInt();

        System.out.print("Enter your City: ");
        String City = sc.next();

        System.out.println("Name is : "+name);
        System.out.println("Age is : "+Age);
        System.out.println("City is : "+City);

        
    }
}