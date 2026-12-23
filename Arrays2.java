import java.util.*;
public class Arrays2
{
    public static void main(String args[])
    {   Scanner sc = new Scanner(System.in);
        int[] marks = new int[3];
        System.out.println("Enter three marks: ");
        for (int i=0;i<3;i++)
        {
            marks[i] = sc.nextInt();
        }
        
        System.out.println("\nMarks are: ");
        for (int i=0;i<3;i++)
        {
            System.out.println(marks[i]);
        }
    }
}