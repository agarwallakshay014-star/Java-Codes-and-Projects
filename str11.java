import java.util.*;

public class str11
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the First String: ");
        String name1 = sc.nextLine();

        System.out.print("Enter the Second Strings: ");
        String name2 = sc.nextLine();

        if (name1.compareTo(name2)==0)
        {
            System.out.print("Strings are Equal!!");

        }
        else
        {
            System.out.print("Strings are not Equal!!");
        }
    }
}