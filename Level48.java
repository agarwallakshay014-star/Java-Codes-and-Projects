import java.util.*;

public class Level48  
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter ID: ");
        String ID = sc.nextLine();

        System.out.print("Enter Department: ");
        String Dept = sc.nextLine();

        System.out.print("Enter Address: ");
        String Address = sc.nextLine();

        System.out.print("Enter Mobile No. : ");
        String Mobile_No = sc.nextLine();

        System.out.print("\n");
        System.out.println("Name is : "+name);
        System.out.println("ID is: "+ID);
        System.out.println("Depatment is : "+Dept);
        System.out.println("Address is : "+Address);
        System.out.println("Mobile No. is: "+Mobile_No);
    }
}