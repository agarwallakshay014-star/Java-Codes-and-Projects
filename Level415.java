import java.util.*;

public class Level415 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter ID: ");
        String ID= sc.nextLine();

        System.out.print("Enter Class: ");
        String cla = sc.nextLine();

        System.out.print("Enter Roll No.: ");
        String Roll= sc.nextLine();

        System.out.print("Enter Father's Name: ");
        String fname = sc.nextLine();

        System.out.print("Enter Mother's Name: ");
        String mname = sc.nextLine();

        System.out.print("Enter Mobile No. : ");
        String m_no = sc.nextLine();

        System.out.print("Enter Address: ");
        String Add = sc.nextLine();

        System.out.println("\nStudent's Details Are: ");
        System.out.println("Student Name is: "+name);
        System.out.println("ID is: "+ID);
        System.out.println("Class is: "+cla);
        System.out.println("Roll No. is: "+Roll);
        System.out.println("Father's Name is: "+fname);
        System.out.println("Mother's Name is: "+mname);
        System.out.println("Mobile Number is: "+m_no);
        System.out.println("Address is: "+Add);
    }
}