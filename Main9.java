import java.util.*;

class Main9
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of A: ");
        int a =sc.nextInt();
        System.out.print("Enter value of B: ");
        int b= sc.nextInt();


        if (a> b)
        {
            System.out.print("A is Greater");
        }
        else if (a ==b )
        {
            System.out.print("Equal");
        }
        else 
        {
            System.out.print("B is Greater");
        }    
    }
}