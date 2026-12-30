
public class Level76c
{
    public static void main(String args[])
    {
        int i =1;
        

        do
        {
            System.out.println("-----Table of "+i + "-----");

            int j=0;
            do
            {
                
                System.out.println(i+ " * "+j+ " = "+(i*j));
                j++;

            }while(j<=10);

            i++;
        }while(i<=10);
    }
}