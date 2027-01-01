
class Employee
{
    String Name ;
    String ID;
    String Department;

    public void printInfo()
    {
        System.out.println("Name       : "+(this.Name));
        System.out.println("ID         : "+(this.ID));
        System.out.println("Department : "+(this.Department));
        System.out.println();
    }

    Employee(String Name, String ID, String Department)
    {
        this.Name = Name;
        this.ID = ID;
        this.Department = Department;
    }
}

public class OOPS9
{
    public static void main(String args[])
    {
        Employee E1 = new Employee("Lakshay","007","IT & Tech");
        Employee E2 = new Employee("Tanishq","001","Conscellor");
        Employee E3 = new Employee("Shyam Ji","014","Universe");

        E1.printInfo();
        E2.printInfo();
        E3.printInfo();
    }
}