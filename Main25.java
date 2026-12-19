import java.util.*;

class Main25
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Natural Number:  ");
        int n= sc.nextInt();

        int sum=0;
        int i=0;
        do 
        {
            sum=i+sum;
            i++;
        }while(i<=n);

        System.out.println("The Sum is : "+sum);
    }
}