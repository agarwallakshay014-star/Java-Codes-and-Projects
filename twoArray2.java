import java.util.*;

public class twoArray2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter No. of Rows: ");
        int r = sc.nextInt();

        System.out.print("Enter No. of Columns: ");
        int c = sc.nextInt();

        int[][] numbers = new int[r][c];

        System.out.println("\nEnter Matrix: ");
        for (int i=0;i<r;i++)
        {
            for (int j=0;j<c;j++)
            {
                numbers[i][j]=sc.nextInt();
            }
        }

        System.out.println("\nMatrix is : ");
        for (int i=0;i<r;i++)
        {
            for (int j=0;j<c;j++)
            {
                System.out.print(numbers[i][j]+ " ");
            }
            System.out.println();
        }

    }
}