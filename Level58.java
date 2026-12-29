import java.util.*;

public class Level58
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Character: ");
        String c = sc.nextLine();

        char ch = c.charAt(0);

        

        if (Character.isUpperCase(ch))
        {
            System.out.print("Upper Case!");
        }
        else if (Character.isLowerCase(ch))
        {
            System.out.print("Lower Case!");
        }
        else 
        {
            System.out.print("Not a Character!");
        }
    }
}