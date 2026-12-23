import java.util.*;

class Arrays1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int[] marks = new int[5];
        
        System.out.print("Enter the Marks of Physics: ");
        marks[0]=sc.nextInt();

        System.out.print("Enter the Marks of Chemistry: ");
        marks[1]=sc.nextInt();

        System.out.print("Enter the Marks of Maths: ");
        marks[2]= sc.nextInt();

        System.out.print("Enter the marks of English: ");
        marks[3]= sc.nextInt();

        System.out.print("Enter the Marks of Hindi: ");
        marks[4]=sc.nextInt();

        System.out.print("\n");

        System.out.println("The Physics marks is : "+marks[0]);

        System.out.println("The Chemistry marks is : "+marks[1]);

        System.out.println("The Maths marks is: "+marks[2]);

        System.out.println("The English marks is: "+marks[3]);

        System.out.println("The Hindi marks is : "+marks[4]);


    }
}