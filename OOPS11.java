
class Employee
{
    String Name;
    String ID;
    String Department;

    public void printInfo()
    {
        System.out.println("Name is    : "+(this.Name));
        System.out.println("ID is      : "+(this.ID) );
        System.out.println("Department : "+(this.Department));
        System.out.println();
    }

    Employee (Employee other)
    {
        this.Name = other.Name;
        this.ID = other.ID;
        this.Department= other.Department;
    }

   
    

    Employee()
    {

    }
}

public class OOPS11
{
    public static void main(String args[])
    {
        Employee E1 = new Employee();
        E1.Name = "Lakshay";
        E1.ID = "007";
        E1.Department ="IT Tech";

        Employee E2 = new Employee(E1);
        E2.printInfo();

        Employee E3 = new Employee(E2);
        E3.printInfo();
    }
}