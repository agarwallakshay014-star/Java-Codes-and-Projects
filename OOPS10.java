
class Student
{
    String Name;
    String Roll_no;
    String Section;

    public void printInfo()
    {
        System.out.println("Name    : "+(this.Name));
        System.out.println("Roll_no : "+(this.Roll_no));
        System.out.println("Section : "+(this.Section));
    }

    Student (Student s2)
    {
        this.Name = s2.Name;
        this.Roll_no = s2.Roll_no;
        this.Section = s2.Section;
    }

    Student()
    {
 
    }
}

public class OOPS10
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        s1.Name = "Lakshay";
        s1.Roll_no = "14";
        s1.Section = "B";

        Student s2 = new Student(s1);
        s2.printInfo();
        
    }
}