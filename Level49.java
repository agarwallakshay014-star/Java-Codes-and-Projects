import java.util.*;

public class Level49 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product Name: ");
        String name= sc.nextLine();

        System.out.print("Enter Price: ");
        Double Price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        Double Quantity = sc.nextDouble();


        System.out.print("\n");
        System.out.println("Product Name is : "+name);

        System.out.println("Price is : "+Price);
        
        System.out.println("Quantity is : "+Quantity);

        Double Total = Price * Quantity;

        System.out.print("Total Bill is : "+Total);
    }
}