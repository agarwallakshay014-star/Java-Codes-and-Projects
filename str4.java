import java.util.*;

public class str4 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter String: ");
        String name = sc.nextLine();

        System.out.println(name);
        System.out.print("Length is: "+name.length());
    }
}