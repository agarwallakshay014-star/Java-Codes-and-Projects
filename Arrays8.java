import java.util.*;

public class Arrays8
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter the Size: ");
        int size=sc.nextInt();

        int numbers[] = new int[size];

        System.out.print("Enter "+size+" numbers: ");
        for (int i=0;i<size;i++)
        {
            numbers[i]=sc.nextInt();
        }

        System.out.print("Enter Which want to find: ");
        int x = sc.nextInt();
        int temp = 0;
        for (int i=0;i<numbers.length;i++)
        {
            if (numbers[i]==x)
            {
                System.out.println("Number find at index: "+i);
                temp = 1;
                break;
            }
        }
        if(temp==0)
        {
            System.out.print("Item Not Found");
        }

        
    }
}
