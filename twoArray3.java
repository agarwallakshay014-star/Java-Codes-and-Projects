import java.util.*;

public class twoArray3
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Number of Rows:  ");
        int r = sc.nextInt();

        System.out.print("Enter Number of Columns: ");
        int c = sc.nextInt();

       int[][] numbers = new int[r][c];
       
       System.out.print("Enter Matrix: \n");

       for (int i=0;i<r;i++)
       {
        for(int j=0;j<c;j++)
        {
            numbers[i][j] =sc.nextInt();
        }
       }
       sc.nextLine();

       System.out.println();
       for (int i=0;i<r;i++)
       {
        for (int j=0;j<c;j++)
        {
            System.out.print(numbers[i][j] + " ");
        }
        System.out.println();
       }

       

       System.out.println("\nEnter Number Which you want to find: ");
       int x = sc.nextInt();
       for (int i=0;i<r;i++)
       {
        for (int j=0;j<c;j++)
        {
            if (x == numbers[i][j])
                System.out.println("Element Find at Location : ("+i +"," +j+")");
            
        }
        
                
       }
       
    }
}