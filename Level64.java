import java.util.*;

public class Level64 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int choice;
        

        do
        {
            
            System.out.println("\n****Area Calculator****");
            System.out.println("1. Circle");
            System.out.println("2. Square");
            System.out.println("3. Rectangle");
            System.out.println("4. Triangle");
            System.out.println("5. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1 :
                    System.out.print("Enter Radius: ");
                    double r = sc.nextDouble();
                    System.out.println("\nArea of Circle : "+(Math.PI *r *r));
                    break;

                case 2 :
                    System.out.print("Enter Side: ");
                    double s = sc.nextDouble();
                    System.out.println("\nArea of Square: "+(s*s));
                    break;

                case 3 : 
                System.out.print("Enter Length: ");
                double lenght = sc.nextDouble();
                System.out.print("Enter Breadth: ");
                double breadth = sc.nextDouble();
                
                System.out.println("\nArea of Rectangle: "+(lenght*breadth));
                break;

                case 4 : 
                System.out.print("Enter Height of Triangle: ");
                double height = sc.nextDouble();

                System.out.print("Enter base of Triangle: ");
                double base = sc.nextDouble();

                System.out.println("\nArea of Triangle : "+ (0.5*height*base));
                break;

                case 5 : 
                System.out.print("\nExiting...");
                break;

                default : 
                System.out.println("\nInvalid choice! Try again.");
            }
    
        }while(choice!=5);
       sc.close();

    }
}