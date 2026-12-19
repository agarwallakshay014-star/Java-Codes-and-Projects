import java.util.*;
class Main12
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter 1st Number: ");
        int a= sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b = sc.nextInt();
        
        System.out.print("Enter 1 for Addition , 2 for Substration, 3 for Multiplication, 4 for Divison, 5 for Remainder: ");
        
        int Calculator = sc.nextInt();
        System.out.print("The Answer is : ");

        switch(Calculator)
        {
            case 1 : int sum = a+b;
                    System.out.println(sum);
                    break;
            case 2 : int Sub = a-b;
                    System.out.println(Sub);
                    break;
            case 3 : int Mul = a*b;
                    System.out.println(Mul);
                    break;
            case 4 : int Div = a/b;
                    System.out.println(Div);
                    break;
            case 5 : int Rem = a%b;
                    System.out.println(Rem);
                    break;        
            default : System.out.println("Enter Correct");        
        }

    }
}