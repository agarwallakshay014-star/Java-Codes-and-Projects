
class Details
{
    String Full_name;
    String age;

    public void  printFull_name()
    {
        System.out.println("Full Name is :"+(this.Full_name));
    }

    public void printAge()
    {
        System.out.println("Age is "+(this.age));
    }
}

public class OOPS2
{
    public static void main(String args[])
    {
        Details Person1 = new Details();
        Person1.Full_name = "Lakshay Agarwal";
        Person1.age = "21";

        Details Person2 = new Details();
        Person2.Full_name = "Tanish";
        Person2.age = "14";

        Person1.printFull_name();
        Person1.printAge();
        Person2.printFull_name();
        Person2.printAge();
        
    }
}