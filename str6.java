
public class str6
{
    public static void main(String args[])
    {
        String name1 = "Lakshay";
        String name2 = "Lakshay1";

        // 1. s1>s2 : +ve Value
        // 2. s1==s2 : 0
        // 3. s1<s2 : -ve value
        if (name1.compareTo(name2)==0)
        {
            System.out.println("Strings are Equal");
        }
        else
        {
            System.out.println("Strings are not Equal");
        }
    }
}