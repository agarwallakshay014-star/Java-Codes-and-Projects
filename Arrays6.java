import java.util.*;

public class Arrays6
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter number of size: ");
        int size = sc.nextInt();

        int numbers[] = new int[size];

        System.out.println("Enter "+ size+" Input: ");
        for(int i=0;i<size;i++)
        {
            numbers[i] = sc.nextInt();
        }

        System.out.println("\nThe Numbers are: ");
        
        
        for (int i=0;i<size;i++)
        {
            System.out.println(numbers[i]);
        }
    }
}