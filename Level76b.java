
public class Level76b 
{
    public static void main(String args[])
    {
        int i=1;
        while(i<=10)
        {
            System.out.println("\n\n----- Table of "+i +" : -----\n");
            int j=0;
            while(j<=10)
            {
                System.out.println(i + " * " +j +" = "+(i*j));
                j++;
            }
            i++;
        }
    }
}