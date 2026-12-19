import java.util.*;

class Main21
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Initial Value: ");
        int i = sc.nextInt();
        System.out.print("Enter the Stopping value: ");
        int a = sc.nextInt();
        int n= i+a;
        System.out.println("The output is : ");
        do 
        {
            System.out.println(i);
            i++;
        }while(i<=n);


    }
}