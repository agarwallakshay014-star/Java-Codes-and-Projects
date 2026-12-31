
class Student
{
    String name;
    int age;
    String M_No;

    public void info()
    {
        System.out.println("Name: "+(this.name));
        System.out.println("Age: "+(this.age));
        System.out.println("Mobile Number: "+(this.M_No));
        System.out.println();
    }
}

public class OOPS4
{
    public static void main(String args[])
    {
        Student student1 = new Student();
        student1.name  = "Lakshay Agarwal";
        student1.age = 21;
        student1.M_No ="1234567891";

        Student student2 = new Student();
        student2.name = "Tanishq Khandelwal";
        student2.age = 14;
        student2.M_No = "9876543219";

        student1.info();
        student2.info();
    }
}