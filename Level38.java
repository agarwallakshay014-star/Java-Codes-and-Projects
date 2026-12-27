import java.util.*;

public class Level38 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Value of First No.: :");
        int a = sc.nextInt();

        System.out.print("Enter Value of Second No. : ");
        int b = sc.nextInt();

        System.out.print("Enter Value of Third No. : ");
        int c = sc. nextInt();

        System.out.print("Enter value of Fourth No. : ");
        int d = sc.nextInt();

        System.out.print("Enter the Value of Fifth No.: ");
        int e = sc.nextInt();

        int Avg = (a+b+c+d+e)/5;

        System.out.print("The Average is : "+Avg);

    }
}