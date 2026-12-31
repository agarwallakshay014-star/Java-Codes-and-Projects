
class Employee
{
    String Name;
    String ID;
    String M_No;
    String Address;
    String Department;

    public void Details()
    {
        System.out.println("Name       : "+(this.Name));
        System.out.println("ID         : "+(this.ID));
        System.out.println("Mobile No. : "+(this.M_No));
        System.out.println("Address    : "+(this.Address));
        System.out.println("Department : "+(this.Department));
        System.out.println();
    }
}

public class OOPS6
{
    public static void main(String args[])
    {
        Employee employee1 = new Employee();
        employee1.Name = "Krati";
        employee1.ID = "011";
        employee1.M_No = "7894561234";
        employee1.Address = "Mansarovar";
        employee1.Department = "IT";

        Employee employee2 = new Employee();
        employee2.Name = "Khushi";
        employee2.ID = "017";
        employee2.M_No = "8956231478";
        employee2.Address ="VDN";
        employee2.Department = "IT & Sales";

        Employee employee3 = new Employee();
        employee3.Name = "Lakshay";
        employee3.ID ="007";
        employee3.M_No = "8956231478";
        employee3.Address = "Sikar Road";
        employee3.Department ="IT & Tech";

        employee1.Details();
        employee2.Details();
        employee3.Details();
    }
}