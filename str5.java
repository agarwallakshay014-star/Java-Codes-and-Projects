import java.util.*;

public class str5
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner (System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("The Name is : "+name);

        //charAt
        System.out.println("\n\nCharacter's Are: ");
        for(int i=0;i<name.length();i++)
        {
            System.out.println(name.charAt(i));
        }
    }
}