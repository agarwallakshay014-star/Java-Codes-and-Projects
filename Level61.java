import java.util.*;
public class Level61 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter value of First: ");
        Double a = sc.nextDouble();

        System.out.print("Enter value of Second : ");
        Double b = sc.nextDouble();

        System.out.println("\n******Choose Choice****** ");
        System.out.print("1 for Addition , 2 for Substraction, 3 for Multiplication, 4 for Divison, 5 for Remainder:  ");
        int op = sc.nextInt();

        
        switch (op)
        {
            case 1 : Double res = a+b;
            System.out.print("\nResult : "+res);
            break;

            case 2:  res = a-b;
            System.out.print("\nResult : "+res);
            break;

            case 3:  res = a*b;
            System.out.print("\nResult : "+res);
            break;

            case 4:  res = a/b;
            System.out.print("\nResult : "+res);
            break;

            case 5:  res = a%b;
            System.out.print("\nResult : "+res);
            break;

            default : System.out.print("\nInvalid Choice!");




                    
        }

    }
}